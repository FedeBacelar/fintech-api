package com.fede.fintech.application.usecase.account;

import com.fede.fintech.application.port.out.account.AccountRepositoryPort;
import com.fede.fintech.domain.enums.AccountStatus;
import com.fede.fintech.domain.enums.Currency;
import com.fede.fintech.domain.model.Account;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GetAllAccountsUseCaseTest {

    @Mock
    private AccountRepositoryPort accountRepository;

    @InjectMocks
    private GetAllAccountsUseCase useCase;

    @Test
    void getsAllAccounts() {
        LocalDateTime now = LocalDateTime.now();
        Account arsAccount = new Account(1L, "ACC-1", BigDecimal.TEN, Currency.ARS, AccountStatus.ACTIVE, 1L, now, now);
        Account usdAccount = new Account(2L, "ACC-2", BigDecimal.ONE, Currency.USD, AccountStatus.ACTIVE, 1L, now, now);
        when(accountRepository.findAll()).thenReturn(List.of(arsAccount, usdAccount));

        List<Account> accounts = useCase.execute();

        assertEquals(2, accounts.size());
        assertEquals(Currency.USD, accounts.get(1).getCurrency());
    }
}
