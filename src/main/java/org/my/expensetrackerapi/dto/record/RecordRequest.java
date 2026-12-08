package org.my.expensetrackerapi.dto.record;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record RecordRequest(
        @NotNull(message = "user_id is required")
        Long userId,

        @NotNull(message = "category_id is required")
        Long categoryId,

        @NotNull(message = "amount is required")
        @Positive(message = "amount must be greater than zero")
        BigDecimal amount
) {}