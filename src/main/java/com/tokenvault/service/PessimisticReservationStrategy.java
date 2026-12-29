package com.tokenvault.service;

import com.tokenvault.domain.Reservation;
import com.tokenvault.domain.Wallet;
import com.tokenvault.dto.ReserveRequest;
import com.tokenvault.dto.ReserveResponse;
import com.tokenvault.exception.InsufficientFundsException;
import com.tokenvault.exception.ResourceNotFoundException;
import com.tokenvault.repository.ReservationRepository;
import com.tokenvault.repository.WalletRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Profile("!optimistic")
public class PessimisticReservationStrategy implements ReservationStrategy {

    private final WalletRepository walletRepository;
    private final ReservationRepository reservationRepository;

    public PessimisticReservationStrategy(
            WalletRepository walletRepository,
            ReservationRepository reservationRepository
    ) {
        this.walletRepository = walletRepository;
        this.reservationRepository = reservationRepository;
    }

    @Override
    @Transactional
    public ReserveResponse reserve(ReserveRequest request) {
        Wallet wallet = walletRepository.findByIdForUpdate(request.walletId())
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
}