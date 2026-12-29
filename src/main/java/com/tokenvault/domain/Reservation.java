package com.tokenvault.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.time.Duration;
import java.time.Instant;

@Entity
@Table(name = "reservations")
public class Reservation {

    public static final Duration DEFAULT_HOLD_TTL = Duration.ofMinutes(5);

    @Id
    @Column(name = "reservation_id", length = 64, nullable = false)
    private String reservationId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "wallet_id", nullable = false)
    private Wallet wallet;

    @Column(name = "reserved_micros", nullable = false)
    private long reservedMicros;

    @Column(name = "settled_micros", nullable = false)
    private long settledMicros;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 16, nullable = false)
    private ReservationStatus status;

    @Column(name = "expires_at", nullable = false)
    private Instant expiresAt;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    protected Reservation() {
    }

    public Reservation(String reservationId, Wallet wallet, long reservedMicros) {
        this(reservationId, wallet, reservedMicros, Instant.now().plus(DEFAULT_HOLD_TTL));
    }

    public Reservation(String reservationId, Wallet wallet, long reservedMicros, Instant expiresAt) {
        Instant now = Instant.now();
        this.reservationId = reservationId;
        this.wallet = wallet;
        this.reservedMicros = reservedMicros;
        this.settledMicros = 0L;
        this.status = ReservationStatus.RESERVED;
        this.expiresAt = expiresAt;
        this.createdAt = now;
        this.updatedAt = now;
    }

    public String getReservationId() {
        return reservationId;
    }

    public Wallet getWallet() {
        return wallet;
    }

    public long getReservedMicros() {
        return reservedMicros;
    }

    public long getSettledMicros() {
        return settledMicros;
    }

    public ReservationStatus getStatus() {
        return status;
    }

    public Instant getExpiresAt() {
        return expiresAt;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void markSettled(long actualAmountMicros) {
        this.settledMicros = actualAmountMicros;
        this.status = ReservationStatus.SETTLED;
        this.updatedAt = Instant.now();
    }

    public void markExpired() {
        this.status = ReservationStatus.EXPIRED;
        this.updatedAt = Instant.now();
    }
}