package com.fede.fintech.domain.model;

import com.fede.fintech.domain.enums.AccountStatus;
import com.fede.fintech.domain.enums.Currency;
import com.fede.fintech.domain.exception.AccountClosedException;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@AllArgsConstructor
public class Account {

    private Long id;
    private final String accountNumber;
    private BigDecimal balance;
    private final Currency currency;
    private AccountStatus status;
    private final Long userId;
    private final LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static Account create(Long userId, BigDecimal initialBalance, Currency currency) {
        LocalDateTime now = LocalDateTime.now();
        return new Account(null, generateAccountNumber(), initialBalance, currency, AccountStatus.ACTIVE, userId, now, now);
    }

    private static String generateAccountNumber() {
        return "ACC-" + UUID.randomUUID();
    }

    public void ensureActive() {
        if (status == AccountStatus.CLOSED) {
            throw new AccountClosedException(id);
        }
    }

    public void deposit(BigDecimal amount) {
        ensureActive();
        balance = balance.add(amount);
        updatedAt = LocalDateTime.now();
    }

    public void withdraw(BigDecimal amount) {
        ensureActive();
        balance = balance.subtract(amount);
        updatedAt = LocalDateTime.now();
    }

    public void close() {
        status = AccountStatus.CLOSED;
        updatedAt = LocalDateTime.now();
    }
}
