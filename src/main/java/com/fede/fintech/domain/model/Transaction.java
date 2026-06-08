package com.fede.fintech.domain.model;

import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
public abstract class Transaction {

    private Long id;
    private final BigDecimal amount;
    private final LocalDateTime createdAt;
    private final Long accountId;

    protected Transaction(Long id, BigDecimal amount, LocalDateTime createdAt, Long accountId) {
        this.id = id;
        this.amount = amount;
        this.createdAt = createdAt;
        this.accountId = accountId;
    }

    public abstract String getType();
}
