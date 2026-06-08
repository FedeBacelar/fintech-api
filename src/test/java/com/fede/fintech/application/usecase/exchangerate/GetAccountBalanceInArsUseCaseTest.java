package com.fede.fintech.application.usecase.exchangerate;

import com.fede.fintech.application.port.out.account.AccountRepositoryPort;
import com.fede.fintech.application.port.out.exchangerate.ExchangeRateProviderPort;
import com.fede.fintech.domain.enums.AccountStatus;
import com.fede.fintech.domain.enums.Currency;
import com.fede.fintech.domain.exception.ExternalExchangeRateException;
import com.fede.fintech.domain.model.Account;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GetAccountBalanceInArsUseCaseTest {
    @Mock
    private AccountRepositoryPort accountRepository;
    @Mock
    private ExchangeRateProviderPort exchangeRateProvider;
    @InjectMocks
    private GetAccountBalanceInArsUseCase useCase;

    @Test
    void convertsUsdBalanceUsingMockedRate() {
        when(accountRepository.findById(1L)).thenReturn(Optional.of(account()));
        when(exchangeRateProvider.getDollarMepBuyRate()).thenReturn(BigDecimal.valueOf(1200));

        BigDecimal balance = useCase.execute(1L);

        assertEquals(0, BigDecimal.valueOf(120000).compareTo(balance));
    }

    @Test
    void failsWhenExchangeProviderFails() {
        when(accountRepository.findById(1L)).thenReturn(Optional.of(account()));
        when(exchangeRateProvider.getDollarMepBuyRate()).thenThrow(new ExternalExchangeRateException("error"));

        assertThrows(ExternalExchangeRateException.class, () -> useCase.execute(1L));
    }

    private Account account() {
        LocalDateTime now = LocalDateTime.now();
        return new Account(1L, "ACC-1", BigDecimal.valueOf(100), Currency.USD, AccountStatus.ACTIVE, 1L, now, now);
    }
}
