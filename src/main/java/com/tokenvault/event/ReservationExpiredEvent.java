package com.tokenvault.event;

import java.time.Instant;

public record ReservationExpiredEvent(
        String eventId,
        String reservationId,
        String walletId,
        Long refundedAmountMicros,
        Instant expiredAt
) {
}