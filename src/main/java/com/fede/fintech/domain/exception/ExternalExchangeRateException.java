package com.fede.fintech.domain.exception;

public class ExternalExchangeRateException extends RuntimeException {
    public ExternalExchangeRateException(String message) {
        super(message);
    }
}
