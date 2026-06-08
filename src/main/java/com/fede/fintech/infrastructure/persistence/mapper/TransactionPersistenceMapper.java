package com.fede.fintech.infrastructure.persistence.mapper;

import com.fede.fintech.domain.model.DepositTransaction;
import com.fede.fintech.domain.model.Transaction;
import com.fede.fintech.domain.model.WithdrawalTransaction;
import com.fede.fintech.infrastructure.persistence.entity.DepositTransactionEntity;
import com.fede.fintech.infrastructure.persistence.entity.TransactionEntity;
import com.fede.fintech.infrastructure.persistence.entity.WithdrawalTransactionEntity;

public class TransactionPersistenceMapper {
    public static Transaction toDomain(TransactionEntity entity) {

        if (entity instanceof DepositTransactionEntity) {
            return new DepositTransaction(
                    entity.getId(),
                    entity.getAmount(),
                    entity.getCreatedAt(),
                    entity.getAccountId()
            );
        }

        return new WithdrawalTransaction(
                entity.getId(),
                entity.getAmount(),
                entity.getCreatedAt(),
                entity.getAccountId()
        );
    }

    public static TransactionEntity toEntity(Transaction transaction) {

        TransactionEntity entity = "DEPOSIT".equals(transaction.getType())
                ? new DepositTransactionEntity()
                : new WithdrawalTransactionEntity();

        entity.setId(transaction.getId());
        entity.setAmount(transaction.getAmount());
        entity.setCreatedAt(transaction.getCreatedAt());
        entity.setAccountId(transaction.getAccountId());
        return entity;
    }
}
