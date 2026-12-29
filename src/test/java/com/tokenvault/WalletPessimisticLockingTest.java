package com.tokenvault;

import com.tokenvault.domain.ReservationStatus;
import com.tokenvault.domain.Wallet;
import com.tokenvault.dto.CreateWalletRequest;
import com.tokenvault.dto.ReserveRequest;
import com.tokenvault.exception.InsufficientFundsException;
import com.tokenvault.repository.ReservationRepository;
import com.tokenvault.repository.WalletRepository;
import com.tokenvault.service.WalletService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(properties = "spring.datasource.hikari.maximum-pool-size=25")
@ActiveProfiles({"test", "pessimistic"})
class WalletPessimisticLockingTest {

    @Autowired
    private WalletService walletService;

    @Autowired
    private WalletRepository walletRepository;

    @Autowired
    private ReservationRepository reservationRepository;

    @Test
    void shouldAllowExactly5ReservesWithPessimisticLocking() throws InterruptedException {
        String walletId = "wallet-pessimistic-" + UUID.randomUUID();
        long initialBalanceMicros = 1_000_000L; // $1.00
        long reserveAmountMicros = 200_000L;    // $0.20
        int threadCount = 20;

        walletService.createWallet(new CreateWalletRequest(walletId, null, initialBalanceMicros));

        ExecutorService executor = Executors.newFixedThreadPool(threadCount);
        CountDownLatch readyLatch = new CountDownLatch(threadCount);
        CountDownLatch startLatch = new CountDownLatch(1);
        CountDownLatch doneLatch = new CountDownLatch(threadCount);

        AtomicInteger successCount = new AtomicInteger();
        AtomicInteger insufficientFundsCount = new AtomicInteger();
        AtomicInteger otherErrorCount = new AtomicInteger();

        long startMs = System.currentTimeMillis();
        for (int i = 0; i < threadCount; i++) {
            executor.submit(() -> {
                readyLatch.countDown();
                try {
                    startLatch.await();
                    walletService.reserve(new ReserveRequest(walletId, reserveAmountMicros));
                    successCount.incrementAndGet();
                } catch (InsufficientFundsException ex) {
                    insufficientFundsCount.incrementAndGet();
                } catch (Exception ex) {
                    otherErrorCount.incrementAndGet();
                } finally {
                    doneLatch.countDown();
                }
            });
        }

        assertTrue(readyLatch.await(10, TimeUnit.SECONDS));
        startLatch.countDown();
        assertTrue(doneLatch.await(30, TimeUnit.SECONDS));
        long elapsedMs = System.currentTimeMillis() - startMs;
        executor.shutdownNow();

        Wallet finalWallet = walletRepository.findById(walletId).orElseThrow();
        long totalReservedRows = reservationRepository.countByWallet_WalletIdAndStatus(
                walletId,
                ReservationStatus.RESERVED
        );

        System.out.println("============ PESSIMISTIC LOCKING (SELECT FOR UPDATE) ============");
        System.out.println("Duration (ms)              : " + elapsedMs);
        System.out.println("Actual Successes           : " + successCount.get());
        System.out.println("Actual 402 Rejections      : " + insufficientFundsCount.get());
        System.out.println("Actual Other Errors        : " + otherErrorCount.get());
        System.out.println("Final available_micros     : " + finalWallet.getAvailableMicros());
        System.out.println("Final reserved_micros      : " + finalWallet.getReservedMicros());
        System.out.println("Total RESERVED rows in DB  : " + totalReservedRows);
        System.out.println("=================================================================");

        assertEquals(5, successCount.get(), "Exactly 5 reserves must succeed");
        assertEquals(15, insufficientFundsCount.get(), "Exactly 15 reserves must be rejected with 402");
        assertEquals(0, otherErrorCount.get(), "No unexpected errors should occur");
        assertEquals(0L, finalWallet.getAvailableMicros(), "Final available_micros must be 0");
        assertEquals(1_000_000L, finalWallet.getReservedMicros(), "Final reserved_micros must be 1_000_000");
        assertEquals(5L, totalReservedRows, "Exactly 5 RESERVED rows must exist in DB");
    }
}