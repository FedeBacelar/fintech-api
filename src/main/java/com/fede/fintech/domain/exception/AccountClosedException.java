package com.fede.fintech.domain.exception;

public class AccountClosedException extends RuntimeException {
    public AccountClosedException(Long id) {
        super("Account is closed" + (id == null ? "" : " with id " + id));
    }
}
