package org.my.expensetrackerapi.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.Instant;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExpenseRecord {
    private Long id;
    private Long userId;
    private Long categoryId;
    private Instant createdAt;
    private BigDecimal amount;
}