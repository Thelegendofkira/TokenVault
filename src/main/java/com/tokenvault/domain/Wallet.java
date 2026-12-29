package com.tokenvault.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Version;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "wallets")
public class Wallet {

    @Id
    @Column(name = "wallet_id", length = 64, nullable = false)
    private String walletId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "organization_id", nullable = false)
    private Organization organization;

    @Column(name = "available_micros", nullable = false)
    private long availableMicros;

    @Column(name = "reserved_micros", nullable = false)
    private long reservedMicros;

    @Version
    @Column(name = "version", nullable = false)
    private long version;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    @OneToMany(mappedBy = "wallet", fetch = FetchType.LAZY)
    private List<Reservation> reservations = new ArrayList<>();

    protected Wallet() {
    }

    public Wallet(String walletId, Organization organization, long initialBalanceMicros) {
        Instant now = Instant.now();
        this.walletId = walletId;
        this.organization = organization;
        this.availableMicros = initialBalanceMicros;
        this.reservedMicros = 0L;
        this.version = 0L;
        this.createdAt = now;
        this.updatedAt = now;
    }

    public String getWalletId() {
        return walletId;
    }

    public Organization getOrganization() {
        return organization;
    }

    public long getAvailableMicros() {
        return availableMicros;
    }

    public long getReservedMicros() {
        return reservedMicros;
    }

    public long getVersion() {
        return version;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    public void reserve(long amountMicros) {
        this.availableMicros = Math.subtractExact(this.availableMicros, amountMicros);
        this.reservedMicros = Math.addExact(this.reservedMicros, amountMicros);
        this.updatedAt = Instant.now();
    }

    public void settle(long reservedAmountMicros, long actualAmountMicros) {
        this.reservedMicros = Math.subtractExact(this.reservedMicros, reservedAmountMicros);
        if (actualAmountMicros < reservedAmountMicros) {
            long refundMicros = Math.subtractExact(reservedAmountMicros, actualAmountMicros);
            this.availableMicros = Math.addExact(this.availableMicros, refundMicros);
        } else if (actualAmountMicros > reservedAmountMicros) {
            long extraChargeMicros = Math.subtractExact(actualAmountMicros, reservedAmountMicros);
            this.availableMicros = Math.subtractExact(this.availableMicros, extraChargeMicros);
        }
        this.updatedAt = Instant.now();
    }

    public void releaseExpiredReservation(long reservedAmountMicros) {
        this.reservedMicros = Math.subtractExact(this.reservedMicros, reservedAmountMicros);
        this.availableMicros = Math.addExact(this.availableMicros, reservedAmountMicros);
        this.updatedAt = Instant.now();
    }
}