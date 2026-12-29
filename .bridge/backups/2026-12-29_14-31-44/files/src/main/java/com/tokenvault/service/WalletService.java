package com.tokenvault.service;

import com.tokenvault.domain.Organization;
import com.tokenvault.domain.Reservation;
import com.tokenvault.domain.ReservationStatus;
import com.tokenvault.domain.Wallet;
import com.tokenvault.dto.CreateWalletRequest;
import com.tokenvault.dto.ReserveRequest;
import com.tokenvault.dto.ReserveResponse;
import com.tokenvault.dto.SettleRequest;
import com.tokenvault.dto.SettleResponse;
import com.tokenvault.dto.WalletResponse;
import com.tokenvault.exception.BadRequestException;
import com.tokenvault.exception.InsufficientFundsException;
import com.tokenvault.exception.ResourceNotFoundException;
import com.tokenvault.repository.OrganizationRepository;
import com.tokenvault.repository.ReservationRepository;
import com.tokenvault.repository.WalletRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Transactional
public class WalletService {

    private static final String DEFAULT_ORG_ID = "default-org";

    private final OrganizationRepository organizationRepository;
    private final WalletRepository walletRepository;
    private final ReservationRepository reservationRepository;

    public WalletService(
            OrganizationRepository organizationRepository,
            WalletRepository walletRepository,
            ReservationRepository reservationRepository
    ) {
        this.organizationRepository = organizationRepository;
        this.walletRepository = walletRepository;
        this.reservationRepository = reservationRepository;
    }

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
        // Intentionally naive implementation: findById -> check in Java -> subtract -> save (no locking yet)
        Wallet wallet = walletRepository.findById(request.walletId())
                .orElseThrow(() -> new ResourceNotFoundException("Wallet not found: " + request.walletId()));

        long amountMicros = request.amountMicros();
        if (wallet.getAvailableMicros() < amountMicros) {
            throw new InsufficientFundsException(
                    "Insufficient funds in wallet '" + wallet.getWalletId()
                            + "': available=" + wallet.getAvailableMicros()
                            + ", requested=" + amountMicros
            );
        }

        wallet.reserve(amountMicros);
        walletRepository.save(wallet);

        Reservation reservation = new Reservation(
                UUID.randomUUID().toString(),
                wallet,
                amountMicros
        );
        reservationRepository.save(reservation);

        return new ReserveResponse(
                reservation.getReservationId(),
                wallet.getWalletId(),
                reservation.getReservedMicros(),
                wallet.getAvailableMicros(),
                wallet.getReservedMicros(),
                reservation.getStatus().name()
        );
    }

    public SettleResponse settle(SettleRequest request) {
        Reservation reservation = reservationRepository.findById(request.reservationId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Reservation not found: " + request.reservationId()
                ));

        if (reservation.getStatus() == ReservationStatus.SETTLED) {
            throw new BadRequestException("Reservation already settled: " + request.reservationId());
        }

        Wallet wallet = reservation.getWallet();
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
}