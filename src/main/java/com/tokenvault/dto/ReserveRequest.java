package com.tokenvault.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record ReserveRequest(
        @NotBlank(message = "walletId must not be blank")
        String walletId,

        @NotNull(message = "amountMicros is required")
        @Positive(message = "amountMicros must be greater than zero")
        Long amountMicros
) {
}