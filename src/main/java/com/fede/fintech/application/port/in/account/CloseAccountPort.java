package com.fede.fintech.application.port.in.account;

import com.fede.fintech.domain.model.Account;

public interface CloseAccountPort {
    Account execute(Long id);
}
