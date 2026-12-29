package com.tokenvault.dto;

public record WalletResponse(
        String walletId,
        String organizationId,
        long availableBalanceMicros,
        long reservedBalanceMicros
) {
}