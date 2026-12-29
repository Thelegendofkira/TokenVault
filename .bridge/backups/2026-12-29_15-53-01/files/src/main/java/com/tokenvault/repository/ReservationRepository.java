package com.tokenvault.repository;

import com.tokenvault.domain.Reservation;
import com.tokenvault.domain.ReservationStatus;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReservationRepository extends JpaRepository<Reservation, String> {

    long countByWallet_WalletIdAndStatus(String walletId, ReservationStatus status);
}