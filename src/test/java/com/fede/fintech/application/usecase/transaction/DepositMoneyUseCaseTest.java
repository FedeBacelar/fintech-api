package com.fede.fintech.application.usecase.transaction;

import com.fede.fintech.application.port.out.account.AccountRepositoryPort;
import com.fede.fintech.application.port.out.transaction.TransactionRepositoryPort;
import com.fede.fintech.domain.enums.AccountStatus;
import com.fede.fintech.domain.enums.Currency;
import com.fede.fintech.domain.exception.AccountClosedException;
import com.fede.fintech.domain.model.Account;
import com.fede.fintech.domain.model.Transaction;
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
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DepositMoneyUseCaseTest {
    @Mock
    private AccountRepositoryPort accountRepository;
    @Mock
    private TransactionRepositoryPort transactionRepository;
    @InjectMocks
    private DepositMoneyUseCase useCase;

    @Test
    void depositsMoneyAndIncreasesBalance() {
        Account account = account(BigDecimal.valueOf(100), AccountStatus.ACTIVE);
        when(accountRepository.findById(1L)).thenReturn(Optional.of(account));
        when(transactionRepository.save(any(Transaction.class))).thenAnswer(invocation -> invocation.getArgument(0));

        useCase.execute(1L, BigDecimal.valueOf(50));

        assertEquals(0, BigDecimal.valueOf(150).compareTo(account.getBalance()));
        verify(transactionRepository).save(any(Transaction.class));
    }

    @Test
    void failsWhenAccountIsClosed() {
        when(accountRepository.findById(1L)).thenReturn(Optional.of(account(BigDecimal.valueOf(100), AccountStatus.CLOSED)));

        assertThrows(AccountClosedException.class, () -> useCase.execute(1L, BigDecimal.TEN));
        verify(transactionRepository, never()).save(any());
    }

    private Account account(BigDecimal balance, AccountStatus status) {
        LocalDateTime now = LocalDateTime.now();
        return new Account(1L, "ACC-1", balance, Currency.ARS, status, 1L, now, now);
    }
}
