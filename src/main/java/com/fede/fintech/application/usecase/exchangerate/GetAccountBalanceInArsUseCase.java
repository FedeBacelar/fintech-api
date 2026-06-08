package com.fede.fintech.application.usecase.exchangerate;

import com.fede.fintech.application.port.in.account.GetAccountBalanceInArsPort;
import com.fede.fintech.application.port.out.account.AccountRepositoryPort;
import com.fede.fintech.application.port.out.exchangerate.ExchangeRateProviderPort;
import com.fede.fintech.domain.enums.Currency;
import com.fede.fintech.domain.exception.AccountNotFoundException;
import com.fede.fintech.domain.exception.BusinessValidationException;
import com.fede.fintech.domain.model.Account;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class GetAccountBalanceInArsUseCase implements GetAccountBalanceInArsPort {

    private final AccountRepositoryPort accountRepository;
    private final ExchangeRateProviderPort exchangeRateProvider;

    @Override
    public BigDecimal execute(Long accountId) {

        Account account = accountRepository.findById(accountId).orElseThrow(() -> new AccountNotFoundException(accountId));

        if (account.getCurrency() != Currency.USD) {
            throw new BusinessValidationException("Balance in ARS can only be calculated for USD accounts");
        }

        return account.getBalance().multiply(exchangeRateProvider.getDollarMepBuyRate());
    }
}
