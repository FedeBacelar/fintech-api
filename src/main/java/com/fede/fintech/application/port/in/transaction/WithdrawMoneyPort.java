package com.fede.fintech.application.port.in.transaction;

import com.fede.fintech.domain.model.Transaction;

import java.math.BigDecimal;

public interface WithdrawMoneyPort {
    Transaction execute(Long accountId, BigDecimal amount);
}
