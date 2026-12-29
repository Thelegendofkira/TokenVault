package com.tokenvault.dto;

public record OrgSummaryResponse(
        String organizationId,
        String organizationName,
        int walletCount,
        int reservationCount,
        long totalAvailableMicros,
        long totalReservedMicros,
        long totalReservationReservedMicros,
        long totalReservationSettledMicros
) {
}