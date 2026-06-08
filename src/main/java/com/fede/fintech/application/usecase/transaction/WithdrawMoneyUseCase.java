package com.fede.fintech.application.usecase.transaction;

import com.fede.fintech.application.port.in.transaction.WithdrawMoneyPort;
import com.fede.fintech.application.port.out.account.AccountRepositoryPort;
import com.fede.fintech.application.port.out.transaction.TransactionRepositoryPort;
import com.fede.fintech.domain.exception.AccountNotFoundException;
import com.fede.fintech.domain.model.Account;
import com.fede.fintech.domain.model.Transaction;
import com.fede.fintech.domain.model.WithdrawalTransaction;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class WithdrawMoneyUseCase implements WithdrawMoneyPort {

    private final AccountRepositoryPort accountRepository;
    private final TransactionRepositoryPort transactionRepository;

    @Override
    @Transactional
    public Transaction execute(Long accountId, BigDecimal amount) {

        Account account = accountRepository.findById(accountId).orElseThrow(() -> new AccountNotFoundException(accountId));

        WithdrawalTransaction transaction = WithdrawalTransaction.create(amount, accountId);

        transaction.apply(account);

        accountRepository.save(account);

        return transactionRepository.save(transaction);
    }
}
