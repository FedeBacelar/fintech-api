package com.fede.fintech.application.port.in.transaction;

import com.fede.fintech.domain.model.Transaction;

import java.util.List;

public interface GetAccountTransactionsPort {
    List<Transaction> execute(Long accountId);
}
