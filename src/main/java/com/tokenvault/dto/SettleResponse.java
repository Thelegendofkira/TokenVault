package com.tokenvault.dto;

public record SettleResponse(
        String reservationId,
        String walletId,
        long reservedAmountMicros,
        long settledAmountMicros,
        long refundedAmountMicros,
        long availableBalanceMicros,
        long totalReservedBalanceMicros,
        String status
) {
}