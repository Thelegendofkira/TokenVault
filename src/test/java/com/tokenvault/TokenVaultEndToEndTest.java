package com.tokenvault;

import com.tokenvault.config.KafkaConfig;
import com.tokenvault.domain.OutboxEvent;
import com.tokenvault.domain.OutboxStatus;
import com.tokenvault.domain.Reservation;
import com.tokenvault.domain.ReservationStatus;
import com.tokenvault.domain.Wallet;
import com.tokenvault.domain.WalletSpendAnalytics;
import com.tokenvault.dto.CreateWalletRequest;
import com.tokenvault.dto.ReserveRequest;
import com.tokenvault.dto.ReserveResponse;
import com.tokenvault.dto.SettleRequest;
import com.tokenvault.exception.InsufficientFundsException;
import com.tokenvault.repository.DeadLetterEventRepository;
import com.tokenvault.repository.LedgerEntryRepository;
import com.tokenvault.repository.OutboxEventRepository;
import com.tokenvault.repository.ProcessedEventRepository;
import com.tokenvault.repository.ReservationRepository;
import com.tokenvault.repository.WalletRepository;
import com.tokenvault.repository.WalletSpendAnalyticsRepository;
import com.tokenvault.service.ReservationExpiryService;
import com.tokenvault.service.WalletService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.kafka.KafkaContainer;
import org.testcontainers.utility.DockerImageName;

import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

import static org.awaitility.Awaitility.await;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Testcontainers
@SpringBootTest(properties = {
        "spring.datasource.hikari.maximum-pool-size=25",
        "spring.kafka.listener.auto-startup=true",
        "tokenvault.scheduling.enabled=true",
        "tokenvault.outbox.poll-delay-ms=200",
        "tokenvault.expiry.poll-delay-ms=60000"
})
class TokenVaultEndToEndTest {

    @Container
    static final PostgreSQLContainer<?> POSTGRES = new PostgreSQLContainer<>("postgres:16-alpine")
            .withDatabaseName("tokenvault")
            .withUsername("tokenvault")
            .withPassword("tokenvault");

    @Container
    static final KafkaContainer KAFKA = new KafkaContainer(DockerImageName.parse("apache/kafka:3.8.1"));

    @DynamicPropertySource
    static void configureProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", POSTGRES::getJdbcUrl);
        registry.add("spring.datasource.username", POSTGRES::getUsername);
        registry.add("spring.datasource.password", POSTGRES::getPassword);
        registry.add("spring.datasource.driver-class-name", () -> "org.postgresql.Driver");
        registry.add("spring.kafka.bootstrap-servers", KAFKA::getBootstrapServers);
    }

    @Autowired
    private WalletService walletService;

    @Autowired
    private ReservationExpiryService reservationExpiryService;

    @Autowired
    private WalletRepository walletRepository;

    @Autowired
    private ReservationRepository reservationRepository;

    @Autowired
    private OutboxEventRepository outboxEventRepository;

    @Autowired
    private LedgerEntryRepository ledgerEntryRepository;

    @Autowired
    private ProcessedEventRepository processedEventRepository;

    @Autowired
    private WalletSpendAnalyticsRepository walletSpendAnalyticsRepository;

    @Autowired
    private DeadLetterEventRepository deadLetterEventRepository;

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    @Test
    void shouldProveConcurrencyOutboxIdempotencyDlqAndZombieExpiryEndToEnd() throws Exception {
        String walletId = "wallet-e2e-" + UUID.randomUUID();
        long initialBalance = 1_000_000L; // $1.00
        long reserveAmount = 200_000L;    // $0.20
        long settleAmount = 150_000L;     // $0.15 (refund $0.05 each)
        int threadCount = 20;

        walletService.createWallet(new CreateWalletRequest(walletId, null, initialBalance));

        // 1. Fire 20 concurrent reservations against a $1.00 wallet
        ExecutorService executor = Executors.newFixedThreadPool(threadCount);
        CountDownLatch readyLatch = new CountDownLatch(threadCount);
        CountDownLatch startLatch = new CountDownLatch(1);
        CountDownLatch doneLatch = new CountDownLatch(threadCount);

        List<String> winningReservationIds = new CopyOnWriteArrayList<>();
        AtomicInteger insufficientFundsCount = new AtomicInteger();
        AtomicInteger unexpectedErrors = new AtomicInteger();

        for (int i = 0; i < threadCount; i++) {
            executor.submit(() -> {
                readyLatch.countDown();
                try {
                    startLatch.await();
                    ReserveResponse res = walletService.reserve(new ReserveRequest(walletId, reserveAmount));
                    winningReservationIds.add(res.reservationId());
                } catch (InsufficientFundsException ex) {
                    insufficientFundsCount.incrementAndGet();
                } catch (Exception ex) {
                    unexpectedErrors.incrementAndGet();
                } finally {
                    doneLatch.countDown();
                }
            });
        }

        assertTrue(readyLatch.await(10, TimeUnit.SECONDS));
        startLatch.countDown();
        assertTrue(doneLatch.await(30, TimeUnit.SECONDS));
        executor.shutdownNow();

        assertEquals(5, winningReservationIds.size(), "Exactly 5 concurrent reservations must succeed");
        assertEquals(15, insufficientFundsCount.get(), "Exactly 15 must fail with 402");
        assertEquals(0, unexpectedErrors.get(), "Zero unexpected errors");

        // 2. Settle all 5 winning reservations (writes 5 UNSENT rows to outbox_events atomically)
        for (String resId : winningReservationIds) {
            walletService.settle(new SettleRequest(resId, settleAmount));
        }

        Wallet settledWallet = walletRepository.findById(walletId).orElseThrow();
        assertEquals(250_000L, settledWallet.getAvailableMicros(), "5 x $0.05 refunded = $0.25 available");
        assertEquals(0L, settledWallet.getReservedMicros(), "All 5 holds settled");

        // 3. Await OutboxPublisher -> Kafka -> Idempotent LedgerConsumer
        await().atMost(Duration.ofSeconds(20)).untilAsserted(() -> {
            assertEquals(5L, ledgerEntryRepository.countByWalletId(walletId));
            WalletSpendAnalytics analytics = walletSpendAnalyticsRepository.findById(walletId).orElseThrow();
            assertEquals(750_000L, analytics.getTotalSpentMicros());
            assertEquals(5L, analytics.getSettlementCount());
            assertEquals(5L, outboxEventRepository.countByTopicAndStatus(
                    KafkaConfig.TOPIC_CREDIT_SETTLED, OutboxStatus.SENT));
        });

        // 4. Loop 6 Sabotage A Proof: Replay an already-processed event -> must NOT double-charge analytics
        OutboxEvent replayedEvent = outboxEventRepository.findByAggregateId(winningReservationIds.get(0)).get(0);
        kafkaTemplate.send(KafkaConfig.TOPIC_CREDIT_SETTLED, walletId, replayedEvent.getPayload())
                .get(5, TimeUnit.SECONDS);

        // Give consumer time to receive the duplicate, then verify totals are unchanged
        Thread.sleep(1500);
        assertEquals(5L, ledgerEntryRepository.countByWalletId(walletId));
        assertEquals(750_000L,
                walletSpendAnalyticsRepository.findById(walletId).orElseThrow().getTotalSpentMicros());

        // 5. Loop 6 Sabotage B Proof: Send poison pill -> must route to dead_letter_events after 3 retries
        kafkaTemplate.send(KafkaConfig.TOPIC_CREDIT_SETTLED, walletId, "{\"broken\": true}")
                .get(5, TimeUnit.SECONDS);

        await().atMost(Duration.ofSeconds(25)).untilAsserted(() ->
                assertTrue(deadLetterEventRepository.count() >= 1,
                        "Poison message must be persisted in dead_letter_events")
        );

        // 6. Loop 7 Proof: Zombie Hold TTL expiry refunds reserved_micros and writes reservation.expired outbox event
        Wallet walletBeforeZombie = walletRepository.findById(walletId).orElseThrow();
        walletBeforeZombie.reserve(100_000L); // available: 150_000, reserved: 100_000
        walletRepository.save(walletBeforeZombie);

        String zombieId = "zombie-res-" + UUID.randomUUID();
        Reservation zombie = new Reservation(
                zombieId,
                walletBeforeZombie,
                100_000L,
                Instant.now().minusSeconds(60)
        );
        reservationRepository.save(zombie);

        int expiredCount = reservationExpiryService.expireZombieReservations();
        assertEquals(1, expiredCount);

        Wallet walletAfterExpiry = walletRepository.findById(walletId).orElseThrow();
        Reservation expiredReservation = reservationRepository.findById(zombieId).orElseThrow();

        assertEquals(ReservationStatus.EXPIRED, expiredReservation.getStatus());
        assertEquals(250_000L, walletAfterExpiry.getAvailableMicros(), "Zombie hold must be refunded");
        assertEquals(0L, walletAfterExpiry.getReservedMicros(), "Reserved balance must return to 0");

        await().atMost(Duration.ofSeconds(15)).untilAsserted(() ->
                assertTrue(outboxEventRepository.countByTopicAndStatus(
                        KafkaConfig.TOPIC_RESERVATION_EXPIRED, OutboxStatus.SENT) >= 1,
                        "reservation.expired outbox event must be published to Kafka")
        );
    }
}