package com.fede.fintech.application.usecase.transaction;

import com.fede.fintech.application.port.out.account.AccountRepositoryPort;
import com.fede.fintech.application.port.out.transaction.TransactionRepositoryPort;
import com.fede.fintech.domain.enums.AccountStatus;
import com.fede.fintech.domain.enums.Currency;
import com.fede.fintech.domain.exception.AccountNotFoundException;
import com.fede.fintech.domain.model.Account;
import com.fede.fintech.domain.model.DepositTransaction;
import com.fede.fintech.domain.model.Transaction;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GetAccountTransactionsUseCaseTest {

    @Mock
    private AccountRepositoryPort accountRepository;
    @Mock
    private TransactionRepositoryPort transactionRepository;

    @InjectMocks
    private GetAccountTransactionsUseCase useCase;

    @Test
    void getsTransactionsForExistingAccount() {
        when(accountRepository.findById(1L)).thenReturn(Optional.of(account()));
        when(transactionRepository.findByAccountId(1L)).thenReturn(List.of(
                new DepositTransaction(1L, BigDecimal.TEN, LocalDateTime.now(), 1L)
        ));

        List<Transaction> transactions = useCase.execute(1L);

        assertEquals(1, transactions.size());
        assertEquals("DEPOSIT", transactions.get(0).getType());
    }

    @Test
    void failsWhenAccountDoesNotExist() {
        when(accountRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(AccountNotFoundException.class, () -> useCase.execute(99L));
        verify(transactionRepository, never()).findByAccountId(99L);
    }

    private Account account() {
        LocalDateTime now = LocalDateTime.now();
        return new Account(1L, "ACC-1", BigDecimal.TEN, Currency.ARS, AccountStatus.ACTIVE, 1L, now, now);
    }
}
