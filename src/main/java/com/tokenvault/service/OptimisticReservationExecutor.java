package com.tokenvault.service;

import com.tokenvault.domain.Reservation;
import com.tokenvault.domain.Wallet;
import com.tokenvault.dto.ReserveRequest;
import com.tokenvault.dto.ReserveResponse;
import com.tokenvault.exception.InsufficientFundsException;
import com.tokenvault.exception.ResourceNotFoundException;
import com.tokenvault.repository.ReservationRepository;
import com.tokenvault.repository.WalletRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Component
public class OptimisticReservationExecutor {

    private final WalletRepository walletRepository;
    private final ReservationRepository reservationRepository;

    public OptimisticReservationExecutor(
            WalletRepository walletRepository,
            ReservationRepository reservationRepository
    ) {
        this.walletRepository = walletRepository;
        this.reservationRepository = reservationRepository;
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public ReserveResponse executeReserve(ReserveRequest request) {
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
        walletRepository.saveAndFlush(wallet);

        Reservation reservation = new Reservation(
                UUID.randomUUID().toString(),
                wallet,
                amountMicros
        );
        reservationRepository.saveAndFlush(reservation);

        return new ReserveResponse(
                reservation.getReservationId(),
                wallet.getWalletId(),
                reservation.getReservedMicros(),
                wallet.getAvailableMicros(),
                wallet.getReservedMicros(),
                reservation.getStatus().name()
        );
    }
}