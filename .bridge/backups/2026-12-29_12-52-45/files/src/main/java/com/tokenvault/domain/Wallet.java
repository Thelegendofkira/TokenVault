package com.tokenvault.domain;

public class Wallet {

    private final String walletId;
    private long availableBalanceMicros;
    private long reservedBalanceMicros;

    public Wallet(String walletId, long initialBalanceMicros) {
        this.walletId = walletId;
        this.availableBalanceMicros = initialBalanceMicros;
        this.reservedBalanceMicros = 0L;
    }

    public String getWalletId() {
        return walletId;
    }

    public long getAvailableBalanceMicros() {
        return availableBalanceMicros;
    }

    public long getReservedBalanceMicros() {
        return reservedBalanceMicros;
    }

    public void reserve(long amountMicros) {
        this.availableBalanceMicros = Math.subtractExact(this.availableBalanceMicros, amountMicros);
        this.reservedBalanceMicros = Math.addExact(this.reservedBalanceMicros, amountMicros);
    }

    public void settle(long reservedAmountMicros, long actualAmountMicros) {
        this.reservedBalanceMicros = Math.subtractExact(this.reservedBalanceMicros, reservedAmountMicros);
        if (actualAmountMicros < reservedAmountMicros) {
            long refundMicros = Math.subtractExact(reservedAmountMicros, actualAmountMicros);
            this.availableBalanceMicros = Math.addExact(this.availableBalanceMicros, refundMicros);
        } else if (actualAmountMicros > reservedAmountMicros) {
            long extraChargeMicros = Math.subtractExact(actualAmountMicros, reservedAmountMicros);
            this.availableBalanceMicros = Math.subtractExact(this.availableBalanceMicros, extraChargeMicros);
        }
    }
}