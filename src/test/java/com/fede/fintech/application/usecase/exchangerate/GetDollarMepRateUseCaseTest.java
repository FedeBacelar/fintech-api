package com.fede.fintech.application.usecase.exchangerate;

import com.fede.fintech.application.port.out.exchangerate.ExchangeRateProviderPort;
import com.fede.fintech.domain.exception.ExternalExchangeRateException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GetDollarMepRateUseCaseTest {

    @Mock
    private ExchangeRateProviderPort exchangeRateProvider;

    @InjectMocks
    private GetDollarMepRateUseCase useCase;

    @Test
    void getsDollarMepRate() {
        when(exchangeRateProvider.getDollarMepBuyRate()).thenReturn(BigDecimal.valueOf(1200));

        BigDecimal rate = useCase.execute();

        assertEquals(0, BigDecimal.valueOf(1200).compareTo(rate));
    }

    @Test
    void failsWhenExchangeProviderFails() {
        when(exchangeRateProvider.getDollarMepBuyRate()).thenThrow(new ExternalExchangeRateException("error"));

        assertThrows(ExternalExchangeRateException.class, () -> useCase.execute());
    }
}
