package com.tokenvault.dto;

public record ReserveResponse(
        String reservationId,
        String walletId,
        long reservedAmountMicros,
        long availableBalanceMicros,
        long totalReservedBalanceMicros,
        String status
) {
}