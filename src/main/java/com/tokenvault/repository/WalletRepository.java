package com.tokenvault.repository;

import com.tokenvault.domain.Wallet;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface WalletRepository extends JpaRepository<Wallet, String> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT w FROM Wallet w WHERE w.walletId = :walletId")
    Optional<Wallet> findByIdForUpdate(@Param("walletId") String walletId);

    @Query("""
            SELECT DISTINCT w
            FROM Wallet w
            JOIN FETCH w.organization
            LEFT JOIN FETCH w.reservations
            WHERE w.organization.id = :organizationId
            """)
    List<Wallet> findAllByOrganizationIdWithReservations(@Param("organizationId") String organizationId);
}