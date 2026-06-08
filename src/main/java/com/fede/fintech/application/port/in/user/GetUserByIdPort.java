package com.fede.fintech.application.port.in.user;

import com.fede.fintech.domain.model.User;

public interface GetUserByIdPort {
    User execute(Long id);
}
