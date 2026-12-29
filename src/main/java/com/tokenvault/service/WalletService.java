package com.tokenvault.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.tokenvault.config.KafkaConfig;
import com.tokenvault.domain.Organization;
import com.tokenvault.domain.OutboxEvent;
import com.tokenvault.domain.Reservation;
import com.tokenvault.domain.ReservationStatus;
import com.tokenvault.domain.Wallet;
import com.tokenvault.dto.CreateWalletRequest;
import com.tokenvault.dto.ReserveRequest;
import com.tokenvault.dto.ReserveResponse;
import com.tokenvault.dto.SettleRequest;
import com.tokenvault.dto.SettleResponse;
import com.tokenvault.dto.WalletResponse;
import com.tokenvault.event.CreditSettledEvent;
import com.tokenvault.exception.BadRequestException;
import com.tokenvault.exception.InsufficientFundsException;
import com.tokenvault.exception.ResourceNotFoundException;
import com.tokenvault.repository.OrganizationRepository;
import com.tokenvault.repository.OutboxEventRepository;
import com.tokenvault.repository.ReservationRepository;
import com.tokenvault.repository.WalletRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.UUID;

@Service
public class WalletService {

    private static final String DEFAULT_ORG_ID = "default-org";

    private final OrganizationRepository organizationRepository;
    private final WalletRepository walletRepository;
    private final ReservationRepository reservationRepository;
    private final OutboxEventRepository outboxEventRepository;
    private final ReservationStrategy reservationStrategy;
    private final ObjectMapper objectMapper;

    public WalletService(
            OrganizationRepository organizationRepository,
            WalletRepository walletRepository,
            ReservationRepository reservationRepository,
            OutboxEventRepository outboxEventRepository,
            ReservationStrategy reservationStrategy,
            ObjectMapper objectMapper
    ) {
        this.organizationRepository = organizationRepository;
        this.walletRepository = walletRepository;
        this.reservationRepository = reservationRepository;
        this.outboxEventRepository = outboxEventRepository;
        this.reservationStrategy = reservationStrategy;
        this.objectMapper = objectMapper;
    }

    @Transactional
    public WalletResponse createWallet(CreateWalletRequest request) {
        if (walletRepository.existsById(request.walletId())) {
            throw new BadRequestException("Wallet already exists: " + request.walletId());
        }

        String orgId = (request.organizationId() == null || request.organizationId().isBlank())
                ? DEFAULT_ORG_ID
                : request.organizationId();

        Organization organization = organizationRepository.findById(orgId)
                .orElseThrow(() -> new ResourceNotFoundException("Organization not found: " + orgId));

        Wallet wallet = new Wallet(request.walletId(), organization, request.initialBalanceMicros());
        walletRepository.save(wallet);

        return new WalletResponse(
                wallet.getWalletId(),
                organization.getId(),
                wallet.getAvailableMicros(),
                wallet.getReservedMicros()
        );
    }

    public ReserveResponse reserve(ReserveRequest request) {
        return reservationStrategy.reserve(request);
    }

    @Transactional
    public SettleResponse settle(SettleRequest request) {
        Reservation reservation = reservationRepository.findById(request.reservationId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Reservation not found: " + request.reservationId()
                ));

        if (reservation.getStatus() == ReservationStatus.SETTLED) {
            throw new BadRequestException("Reservation already settled: " + request.reservationId());
        }
        if (reservation.getStatus() == ReservationStatus.EXPIRED) {
            throw new BadRequestException("Reservation already expired: " + request.reservationId());
        }

        Wallet wallet = walletRepository.findByIdForUpdate(reservation.getWallet().getWalletId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Wallet not found: " + reservation.getWallet().getWalletId()
                ));

        long reservedAmountMicros = reservation.getReservedMicros();
        long actualAmountMicros = request.actualAmountMicros();

        if (actualAmountMicros > reservedAmountMicros) {
            long extraNeededMicros = Math.subtractExact(actualAmountMicros, reservedAmountMicros);
            if (wallet.getAvailableMicros() < extraNeededMicros) {
                throw new InsufficientFundsException(
                        "Insufficient available funds to cover settlement overage: available="
                                + wallet.getAvailableMicros()
                                + ", extraNeeded=" + extraNeededMicros
                );
            }
        }

        wallet.settle(reservedAmountMicros, actualAmountMicros);
        walletRepository.save(wallet);

        reservation.markSettled(actualAmountMicros);
        reservationRepository.save(reservation);

        long refundedAmountMicros = actualAmountMicros < reservedAmountMicros
                ? Math.subtractExact(reservedAmountMicros, actualAmountMicros)
                : 0L;

        // Loop 5: Atomic Transactional Outbox write (NO synchronous Kafka call inside @Transactional!)
        String eventId = UUID.randomUUID().toString();
        CreditSettledEvent settledEvent = new CreditSettledEvent(
                eventId,
                reservation.getReservationId(),
                wallet.getWalletId(),
                reservedAmountMicros,
                actualAmountMicros,
                refundedAmountMicros,
                Instant.now()
        );

        outboxEventRepository.save(new OutboxEvent(
                eventId,
                "RESERVATION",
                reservation.getReservationId(),
                "CREDIT_SETTLED",
                KafkaConfig.TOPIC_CREDIT_SETTLED,
                wallet.getWalletId(),
                serialize(settledEvent)
        ));

        return new SettleResponse(
                reservation.getReservationId(),
                wallet.getWalletId(),
                reservedAmountMicros,
                actualAmountMicros,
                refundedAmountMicros,
                wallet.getAvailableMicros(),
                wallet.getReservedMicros(),
                reservation.getStatus().name()
        );
    }

    private String serialize(Object event) {
        try {
            return objectMapper.writeValueAsString(event);
        } catch (JsonProcessingException ex) {
            throw new IllegalStateException("Failed to serialize outbox event", ex);
        }
    }
}