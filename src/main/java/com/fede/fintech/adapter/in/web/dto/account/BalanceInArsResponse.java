package com.fede.fintech.adapter.in.web.dto.account;

import java.math.BigDecimal;

public record BalanceInArsResponse(
        Long accountId,
        BigDecimal balanceInArs
) {
}
