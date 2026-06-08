package com.fede.fintech.adapter.in.web.controller;

import com.fede.fintech.adapter.in.web.dto.transaction.MoneyOperationRequest;
import com.fede.fintech.adapter.in.web.dto.transaction.TransactionResponse;
import com.fede.fintech.adapter.in.web.mapper.TransactionWebMapper;
import com.fede.fintech.application.port.in.transaction.DepositMoneyPort;
import com.fede.fintech.application.port.in.transaction.GetAccountTransactionsPort;
import com.fede.fintech.application.port.in.transaction.WithdrawMoneyPort;
import com.fede.fintech.domain.model.Transaction;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/accounts/{accountId}")
@RequiredArgsConstructor
public class TransactionController {

    private final DepositMoneyPort depositMoneyPort;
    private final WithdrawMoneyPort withdrawMoneyPort;
    private final GetAccountTransactionsPort getAccountTransactionsPort;

    @PostMapping("/deposits")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Deposit money")
    public TransactionResponse deposit(@PathVariable Long accountId, @Valid @RequestBody MoneyOperationRequest request) {
        BigDecimal amount = request.amount();

        Transaction transaction = depositMoneyPort.execute(accountId, amount);

        return TransactionWebMapper.toResponse(transaction);
    }

    @PostMapping("/withdrawals")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Withdraw money")
    public TransactionResponse withdraw(@PathVariable Long accountId, @Valid @RequestBody MoneyOperationRequest request) {
        BigDecimal amount = request.amount();

        Transaction transaction = withdrawMoneyPort.execute(accountId, amount);

        return TransactionWebMapper.toResponse(transaction);
    }

    @GetMapping("/transactions")
    @Operation(summary = "List account transactions")
    public List<TransactionResponse> transactions(@PathVariable Long accountId) {
        List<Transaction> transactions = getAccountTransactionsPort.execute(accountId);

        return transactions.stream()
                .map(transaction -> TransactionWebMapper.toResponse(transaction))
                .toList();
    }
}
