package com.tokenvault.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.Instant;

@Entity
@Table(name = "ledger_entries")
public class LedgerEntry {

    @Id
    @Column(name = "id", length = 64, nullable = false)
    private String id;

    @Column(name = "event_id", length = 64, nullable = false, unique = true)
    private String eventId;

    @Column(name = "reservation_id", length = 64, nullable = false)
    private String reservationId;

    @Column(name = "wallet_id", length = 64, nullable = false)
    private String walletId;

    @Column(name = "amount_micros", nullable = false)
    private long amountMicros;

    @Column(name = "event_type", length = 64, nullable = false)
    private String eventType;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    protected LedgerEntry() {
    }

    public LedgerEntry(
            String id,
            String eventId,
            String reservationId,
            String walletId,
            long amountMicros,
            String eventType
    ) {
        this.id = id;
        this.eventId = eventId;
        this.reservationId = reservationId;
        this.walletId = walletId;
        this.amountMicros = amountMicros;
        this.eventType = eventType;
        this.createdAt = Instant.now();
    }

    public String getId() {
        return id;
    }

    public String getEventId() {
        return eventId;
    }

    public String getReservationId() {
        return reservationId;
    }

    public String getWalletId() {
        return walletId;
    }

    public long getAmountMicros() {
        return amountMicros;
    }

    public String getEventType() {
        return eventType;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}