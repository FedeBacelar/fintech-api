package com.fede.fintech.application.port.out.transaction;

import com.fede.fintech.domain.model.Transaction;

import java.util.List;

public interface TransactionRepositoryPort {
    Transaction save(Transaction transaction);
    List<Transaction> findByAccountId(Long accountId);
}
