package com.tokenvault.service;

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
import com.tokenvault.repository.ReservationRepository;
import com.tokenvault.repository.WalletRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class WalletService {

    private final WalletRepository walletRepository;
    private final ReservationRepository reservationRepository;

    public WalletService(
            WalletRepository walletRepository,
            ReservationRepository reservationRepository
    ) {
        this.walletRepository = walletRepository;
        this.reservationRepository = reservationRepository;
    }

    public WalletResponse createWallet(CreateWalletRequest request) {
        if (walletRepository.existsById(request.walletId())) {
            throw new BadRequestException("Wallet already exists: " + request.walletId());
        }

        Wallet wallet = new Wallet(request.walletId(), request.initialBalanceMicros());
        walletRepository.save(wallet);

        return new WalletResponse(
                wallet.getWalletId(),
                wallet.getAvailableBalanceMicros(),
                wallet.getReservedBalanceMicros()
        );
    }

    public ReserveResponse reserve(ReserveRequest request) {
        Wallet wallet = walletRepository.findById(request.walletId())
                .orElseThrow(() -> new ResourceNotFoundException("Wallet not found: " + request.walletId()));

        long amountMicros = request.amountMicros();
        if (wallet.getAvailableBalanceMicros() < amountMicros) {
            throw new InsufficientFundsException(
                    "Insufficient funds in wallet '" + wallet.getWalletId()
                            + "': available=" + wallet.getAvailableBalanceMicros()
                            + ", requested=" + amountMicros
            );
        }

        wallet.reserve(amountMicros);
        walletRepository.save(wallet);

        Reservation reservation = new Reservation(
                UUID.randomUUID().toString(),
                wallet.getWalletId(),
                amountMicros
        );
        reservationRepository.save(reservation);

        return new ReserveResponse(
                reservation.getReservationId(),
                wallet.getWalletId(),
                reservation.getReservedAmountMicros(),
                wallet.getAvailableBalanceMicros(),
                wallet.getReservedBalanceMicros(),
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

        Wallet wallet = walletRepository.findById(reservation.getWalletId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Wallet not found: " + reservation.getWalletId()
                ));

        long reservedAmountMicros = reservation.getReservedAmountMicros();
        long actualAmountMicros = request.actualAmountMicros();

        if (actualAmountMicros > reservedAmountMicros) {
            long extraNeededMicros = Math.subtractExact(actualAmountMicros, reservedAmountMicros);
            if (wallet.getAvailableBalanceMicros() < extraNeededMicros) {
                throw new InsufficientFundsException(
                        "Insufficient available funds to cover settlement overage: available="
                                + wallet.getAvailableBalanceMicros()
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
                wallet.getAvailableBalanceMicros(),
                wallet.getReservedBalanceMicros(),
                reservation.getStatus().name()
        );
    }
}