package com.tokenvault.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.Instant;

@Entity
@Table(name = "wallet_spend_analytics")
public class WalletSpendAnalytics {

    @Id
    @Column(name = "wallet_id", length = 64, nullable = false)
    private String walletId;

    @Column(name = "total_spent_micros", nullable = false)
    private long totalSpentMicros;

    @Column(name = "settlement_count", nullable = false)
    private long settlementCount;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    protected WalletSpendAnalytics() {
    }

    public WalletSpendAnalytics(String walletId, long totalSpentMicros, long settlementCount) {
        this.walletId = walletId;
        this.totalSpentMicros = totalSpentMicros;
        this.settlementCount = settlementCount;
        this.updatedAt = Instant.now();
    }

    public String getWalletId() {
        return walletId;
    }

    public long getTotalSpentMicros() {
        return totalSpentMicros;
    }

    public long getSettlementCount() {
        return settlementCount;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}