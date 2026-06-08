package com.fede.fintech.adapter.in.web.dto.transaction;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TransactionResponse(
        Long id,
        String type,
        BigDecimal amount,
        LocalDateTime createdAt,
        Long accountId
) {
}
