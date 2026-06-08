package com.fede.fintech.adapter.in.web.mapper;

import com.fede.fintech.adapter.in.web.dto.transaction.TransactionResponse;
import com.fede.fintech.domain.model.Transaction;

public class TransactionWebMapper {

    public static TransactionResponse toResponse(Transaction transaction) {
        return new TransactionResponse(
                transaction.getId(),
                transaction.getType(),
                transaction.getAmount(),
                transaction.getCreatedAt(),
                transaction.getAccountId()
        );
    }
}
