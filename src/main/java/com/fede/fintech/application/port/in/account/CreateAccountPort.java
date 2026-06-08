package com.fede.fintech.application.port.in.account;

import com.fede.fintech.domain.enums.Currency;
import com.fede.fintech.domain.model.Account;

import java.math.BigDecimal;

public interface CreateAccountPort {
    Account execute(Long userId, BigDecimal initialBalance, Currency currency);
}
