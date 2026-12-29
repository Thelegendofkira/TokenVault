package com.tokenvault.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public record SettleRequest(
        @NotBlank(message = "reservationId must not be blank")
        String reservationId,

        @NotNull(message = "actualAmountMicros is required")
        @PositiveOrZero(message = "actualAmountMicros must not be negative")
        Long actualAmountMicros
) {
}