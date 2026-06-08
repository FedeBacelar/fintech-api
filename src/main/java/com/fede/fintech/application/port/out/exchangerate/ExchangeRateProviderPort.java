package com.fede.fintech.application.port.out.exchangerate;

import java.math.BigDecimal;

public interface ExchangeRateProviderPort {
    BigDecimal getDollarMepBuyRate();
}
