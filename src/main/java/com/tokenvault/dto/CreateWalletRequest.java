package com.tokenvault.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public record CreateWalletRequest(
        @NotBlank(message = "walletId must not be blank")
        String walletId,

        String organizationId,

        @NotNull(message = "initialBalanceMicros is required")
        @PositiveOrZero(message = "initialBalanceMicros must not be negative")
        Long initialBalanceMicros
) {
}