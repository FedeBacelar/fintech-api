package com.fede.fintech.infrastructure.persistence.adapter;

import com.fede.fintech.application.port.out.transaction.TransactionRepositoryPort;
import com.fede.fintech.domain.model.Transaction;
import com.fede.fintech.infrastructure.persistence.mapper.TransactionPersistenceMapper;
import com.fede.fintech.infrastructure.persistence.repository.TransactionJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class TransactionPersistenceAdapter implements TransactionRepositoryPort {

    private final TransactionJpaRepository repository;

    public Transaction save(Transaction transaction) {
        return TransactionPersistenceMapper.toDomain(repository.save(TransactionPersistenceMapper.toEntity(transaction)));
    }

    public List<Transaction> findByAccountId(Long accountId) {
        return repository.findByAccountId(accountId).stream()
                .map(transactionEntity -> TransactionPersistenceMapper.toDomain(transactionEntity))
                .toList();
    }
}
