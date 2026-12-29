package com.tokenvault.repository;

import com.tokenvault.domain.WalletSpendAnalytics;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.Instant;

public interface WalletSpendAnalyticsRepository extends JpaRepository<WalletSpendAnalytics, String> {

    @Modifying
    @Query(
            value = """
                    INSERT INTO wallet_spend_analytics (wallet_id, total_spent_micros, settlement_count, updated_at)
                    VALUES (:walletId, :amountMicros, 1, :updatedAt)
                    ON CONFLICT (wallet_id) DO UPDATE
                    SET total_spent_micros = wallet_spend_analytics.total_spent_micros + EXCLUDED.total_spent_micros,
                        settlement_count   = wallet_spend_analytics.settlement_count + 1,
                        updated_at         = EXCLUDED.updated_at
                    """,
            nativeQuery = true
    )
    void incrementSpend(
            @Param("walletId") String walletId,
            @Param("amountMicros") long amountMicros,
            @Param("updatedAt") Instant updatedAt
    );
}