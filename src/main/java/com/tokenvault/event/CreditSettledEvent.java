package com.tokenvault.event;

import java.time.Instant;

public record CreditSettledEvent(
        String eventId,
        String reservationId,
        String walletId,
        Long reservedAmountMicros,
        Long actualAmountMicros,
        Long refundedAmountMicros,
        Instant occurredAt
) {
}