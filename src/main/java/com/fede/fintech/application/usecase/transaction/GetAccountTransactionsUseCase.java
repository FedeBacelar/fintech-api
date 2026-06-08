package com.fede.fintech.application.usecase.transaction;

import com.fede.fintech.application.port.in.transaction.GetAccountTransactionsPort;
import com.fede.fintech.application.port.out.account.AccountRepositoryPort;
import com.fede.fintech.application.port.out.transaction.TransactionRepositoryPort;
import com.fede.fintech.domain.exception.AccountNotFoundException;
import com.fede.fintech.domain.model.Account;
import com.fede.fintech.domain.model.Transaction;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class GetAccountTransactionsUseCase implements GetAccountTransactionsPort {

    private final AccountRepositoryPort accountRepository;
    private final TransactionRepositoryPort transactionRepository;

    @Override
    public List<Transaction> execute(Long accountId) {
        Optional<Account> account = accountRepository.findById(accountId);
        account.orElseThrow(() -> new AccountNotFoundException(accountId));

        List<Transaction> transactions = transactionRepository.findByAccountId(accountId);

        return transactions;
    }
}
