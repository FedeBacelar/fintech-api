package com.fede.fintech.adapter.in.web.dto.account;

import com.fede.fintech.domain.enums.AccountStatus;
import com.fede.fintech.domain.enums.Currency;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record AccountResponse(
        Long id,
        String accountNumber,
        BigDecimal balance,
        Currency currency,
        AccountStatus status,
        Long userId,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
