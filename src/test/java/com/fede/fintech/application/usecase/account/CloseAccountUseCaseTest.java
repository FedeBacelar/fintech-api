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
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CloseAccountUseCaseTest {

    @Mock
    private AccountRepositoryPort accountRepository;
    @InjectMocks
    private CloseAccountUseCase useCase;

    @Test
    void closesAccount() {
        LocalDateTime now = LocalDateTime.now();
        Account account = new Account(1L, "ACC-1", BigDecimal.TEN, Currency.ARS, AccountStatus.ACTIVE, 1L, now, now);
        when(accountRepository.findById(1L)).thenReturn(Optional.of(account));
        when(accountRepository.save(any(Account.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Account closed = useCase.execute(1L);

        assertEquals(AccountStatus.CLOSED, closed.getStatus());
    }
}
