package com.fede.fintech.adapter.in.web.controller;

import com.fede.fintech.adapter.in.web.dto.account.AccountResponse;
import com.fede.fintech.adapter.in.web.dto.account.BalanceInArsResponse;
import com.fede.fintech.adapter.in.web.dto.account.CreateAccountRequest;
import com.fede.fintech.adapter.in.web.mapper.AccountWebMapper;
import com.fede.fintech.application.port.in.account.CloseAccountPort;
import com.fede.fintech.application.port.in.account.CreateAccountPort;
import com.fede.fintech.application.port.in.account.GetAccountBalanceInArsPort;
import com.fede.fintech.application.port.in.account.GetAccountByIdPort;
import com.fede.fintech.application.port.in.account.GetAllAccountsPort;
import com.fede.fintech.domain.model.Account;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/accounts")
@RequiredArgsConstructor
public class AccountController {
    
    private final CreateAccountPort createAccountPort;
    private final GetAllAccountsPort getAllAccountsPort;
    private final GetAccountByIdPort getAccountByIdPort;
    private final CloseAccountPort closeAccountPort;
    private final GetAccountBalanceInArsPort getAccountBalanceInArsPort;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create account")
    public AccountResponse create(@Valid @RequestBody CreateAccountRequest request) {

        Long userId = request.userId();
        var initialBalance = request.initialBalance();
        var currency = request.currency();

        Account createdAccount = createAccountPort.execute(userId, initialBalance, currency);

        return AccountWebMapper.toResponse(createdAccount);
    }

    @GetMapping
    @Operation(summary = "List accounts")
    public List<AccountResponse> findAll() {

        List<Account> accounts = getAllAccountsPort.execute();

        return accounts.stream()
                .map(account -> AccountWebMapper.toResponse(account))
                .toList();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get account by id")
    public AccountResponse findById(@PathVariable("id") Long accountId) {

        Account account = getAccountByIdPort.execute(accountId);

        return AccountWebMapper.toResponse(account);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Close account")
    public AccountResponse close(@PathVariable("id") Long accountId) {

        Account closedAccount = closeAccountPort.execute(accountId);

        return AccountWebMapper.toResponse(closedAccount);
    }

    @GetMapping("/{accountId}/balance-in-ars")
    @Operation(summary = "Get USD account balance converted to ARS")
    public BalanceInArsResponse balanceInArs(@PathVariable Long accountId) {
        var balanceInArs = getAccountBalanceInArsPort.execute(accountId);

        return new BalanceInArsResponse(accountId, balanceInArs);
    }
}
