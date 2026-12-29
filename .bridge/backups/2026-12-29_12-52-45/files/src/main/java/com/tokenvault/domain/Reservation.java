package com.tokenvault.domain;

public class Reservation {

    private final String reservationId;
    private final String walletId;
    private final long reservedAmountMicros;
    private long settledAmountMicros;
    private ReservationStatus status;

    public Reservation(String reservationId, String walletId, long reservedAmountMicros) {
        this.reservationId = reservationId;
        this.walletId = walletId;
        this.reservedAmountMicros = reservedAmountMicros;
        this.settledAmountMicros = 0L;
        this.status = ReservationStatus.RESERVED;
    }

    public String getReservationId() {
        return reservationId;
    }

    public String getWalletId() {
        return walletId;
    }

    public long getReservedAmountMicros() {
        return reservedAmountMicros;
    }

    public long getSettledAmountMicros() {
        return settledAmountMicros;
    }

    public ReservationStatus getStatus() {
        return status;
    }

    public void markSettled(long actualAmountMicros) {
        this.settledAmountMicros = actualAmountMicros;
        this.status = ReservationStatus.SETTLED;
    }
}