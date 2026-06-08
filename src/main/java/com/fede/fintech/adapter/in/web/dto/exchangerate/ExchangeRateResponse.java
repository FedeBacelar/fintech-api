package com.fede.fintech.adapter.in.web.dto.exchangerate;

import java.math.BigDecimal;

public record ExchangeRateResponse(
        String name,
        BigDecimal buyRate
) {
}
