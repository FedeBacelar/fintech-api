package com.fede.fintech.domain.model;

import com.fede.fintech.domain.exception.InsufficientBalanceException;
import com.fede.fintech.domain.exception.InvalidTransactionAmountException;
import com.fede.fintech.domain.operation.AccountOperation;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class WithdrawalTransaction extends Transaction implements AccountOperation {

    public WithdrawalTransaction(Long id, BigDecimal amount, LocalDateTime createdAt, Long accountId) {
        super(id, amount, createdAt, accountId);
    }

    public static WithdrawalTransaction create(BigDecimal amount, Long accountId) {
        return new WithdrawalTransaction(null, amount, LocalDateTime.now(), accountId);
    }

    @Override
    public void apply(Account account) {
        validateAmount();
        if (account.getBalance().compareTo(getAmount()) < 0) {
            throw new InsufficientBalanceException();
        }
        account.withdraw(getAmount());
    }

    private void validateAmount() {
        if (getAmount() == null || getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidTransactionAmountException();
        }
    }

    @Override
    public String getType() {
        return "WITHDRAWAL";
    }
}
