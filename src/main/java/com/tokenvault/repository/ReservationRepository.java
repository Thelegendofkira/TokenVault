package com.tokenvault.repository;

import com.tokenvault.domain.Reservation;
import com.tokenvault.domain.ReservationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.Instant;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, String> {

    long countByWallet_WalletIdAndStatus(String walletId, ReservationStatus status);

    @Query(
            value = """
                    SELECT * FROM reservations
                    WHERE status = 'RESERVED' AND expires_at <= :now
                    ORDER BY expires_at ASC
                    LIMIT 50
                    FOR UPDATE SKIP LOCKED
                    """,
            nativeQuery = true
    )
    List<Reservation> findExpiredReservationsForUpdateSkipLocked(@Param("now") Instant now);
}