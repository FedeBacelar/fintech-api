package com.fede.fintech.domain.model;

import com.fede.fintech.domain.exception.InvalidTransactionAmountException;
import com.fede.fintech.domain.operation.AccountOperation;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class DepositTransaction extends Transaction implements AccountOperation {

    public DepositTransaction(Long id, BigDecimal amount, LocalDateTime createdAt, Long accountId) {
        super(id, amount, createdAt, accountId);
    }

    public static DepositTransaction create(BigDecimal amount, Long accountId) {
        return new DepositTransaction(null, amount, LocalDateTime.now(), accountId);
    }

    @Override
    public void apply(Account account) {
        validateAmount();
        account.deposit(getAmount());
    }

    private void validateAmount() {
        if (getAmount() == null || getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidTransactionAmountException();
        }
    }

    @Override
    public String getType() {
        return "DEPOSIT";
    }
}
