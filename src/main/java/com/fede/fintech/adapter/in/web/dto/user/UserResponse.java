package com.fede.fintech.adapter.in.web.dto.user;

import java.time.LocalDateTime;

public record UserResponse(
        Long id,
        String firstName,
        String lastName,
        String email,
        String documentNumber,
        LocalDateTime createdAt
) {
}
