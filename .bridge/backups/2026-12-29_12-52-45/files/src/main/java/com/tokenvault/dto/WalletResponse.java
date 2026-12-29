package com.tokenvault.dto;

public record WalletResponse(
        String walletId,
        long availableBalanceMicros,
        long reservedBalanceMicros
) {
}