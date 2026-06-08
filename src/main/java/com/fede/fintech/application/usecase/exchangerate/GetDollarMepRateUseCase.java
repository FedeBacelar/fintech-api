package com.fede.fintech.application.usecase.exchangerate;

import com.fede.fintech.application.port.in.exchangerate.GetDollarMepRatePort;
import com.fede.fintech.application.port.out.exchangerate.ExchangeRateProviderPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class GetDollarMepRateUseCase implements GetDollarMepRatePort {

    private final ExchangeRateProviderPort exchangeRateProvider;

    @Override
    public BigDecimal execute() {
        BigDecimal dollarMepBuyRate = exchangeRateProvider.getDollarMepBuyRate();

        return dollarMepBuyRate;
    }
}
