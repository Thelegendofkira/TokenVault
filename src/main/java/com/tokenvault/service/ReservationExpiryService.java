package com.tokenvault.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.tokenvault.config.KafkaConfig;
import com.tokenvault.domain.OutboxEvent;
import com.tokenvault.domain.Reservation;
import com.tokenvault.domain.Wallet;
import com.tokenvault.event.ReservationExpiredEvent;
import com.tokenvault.repository.OutboxEventRepository;
import com.tokenvault.repository.ReservationRepository;
import com.tokenvault.repository.WalletRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
public class ReservationExpiryService {

    private final ReservationRepository reservationRepository;
    private final WalletRepository walletRepository;
    private final OutboxEventRepository outboxEventRepository;
    private final ObjectMapper objectMapper;

    public ReservationExpiryService(
            ReservationRepository reservationRepository,
            WalletRepository walletRepository,
            OutboxEventRepository outboxEventRepository,
            ObjectMapper objectMapper
    ) {
        this.reservationRepository = reservationRepository;
        this.walletRepository = walletRepository;
        this.outboxEventRepository = outboxEventRepository;
        this.objectMapper = objectMapper;
    }

    @Scheduled(fixedDelayString = "${tokenvault.expiry.poll-delay-ms:5000}")
    @Transactional
    public int expireZombieReservations() {
        Instant now = Instant.now();
        List<Reservation> expired = reservationRepository.findExpiredReservationsForUpdateSkipLocked(now);
        if (expired.isEmpty()) {
            return 0;
        }

        for (Reservation reservation : expired) {
            Wallet wallet = walletRepository.findByIdForUpdate(reservation.getWallet().getWalletId())
                    .orElseThrow(() -> new IllegalStateException(
                            "Wallet missing for expired reservation: " + reservation.getReservationId()
                    ));

            wallet.releaseExpiredReservation(reservation.getReservedMicros());
            walletRepository.save(wallet);

            reservation.markExpired();
            reservationRepository.save(reservation);

            String eventId = UUID.randomUUID().toString();
            ReservationExpiredEvent expiredEvent = new ReservationExpiredEvent(
                    eventId,
                    reservation.getReservationId(),
                    wallet.getWalletId(),
                    reservation.getReservedMicros(),
                    now
            );

            outboxEventRepository.save(new OutboxEvent(
                    eventId,
                    "RESERVATION",
                    reservation.getReservationId(),
                    "RESERVATION_EXPIRED",
                    KafkaConfig.TOPIC_RESERVATION_EXPIRED,
                    wallet.getWalletId(),
                    serialize(expiredEvent)
            ));
        }
        return expired.size();
    }

    private String serialize(Object event) {
        try {
            return objectMapper.writeValueAsString(event);
        } catch (JsonProcessingException ex) {
            throw new IllegalStateException("Failed to serialize reservation.expired outbox event", ex);
        }
    }
}