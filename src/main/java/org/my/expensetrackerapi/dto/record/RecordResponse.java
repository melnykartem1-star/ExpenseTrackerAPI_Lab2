package org.my.expensetrackerapi.dto.record;

import java.math.BigDecimal;
import java.time.Instant;

public record RecordResponse(
        Long id,
        Long userId,
        Long categoryId,
        Instant createdAt,
        BigDecimal amount
) {}
