package com.fede.fintech.adapter.in.web.mapper;

import com.fede.fintech.adapter.in.web.dto.user.UserResponse;
import com.fede.fintech.domain.model.User;

public class UserWebMapper {

    public static UserResponse toResponse(User user) {
        return new UserResponse(
                user.getId(),
                user.getFirstName(),
                user.getLastName(),
                user.getEmail(),
                user.getDocumentNumber(),
                user.getCreatedAt()
        );
    }
}
