package com.fede.fintech.application.port.in.account;

import java.math.BigDecimal;

public interface GetAccountBalanceInArsPort {
    BigDecimal execute(Long accountId);
}
