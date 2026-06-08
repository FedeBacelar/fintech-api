package com.fede.fintech.infrastructure.persistence.mapper;

import com.fede.fintech.domain.model.User;
import com.fede.fintech.infrastructure.persistence.entity.UserEntity;

public class UserPersistenceMapper {
    public static User toDomain(UserEntity entity) {
        return new User(
                entity.getId(),
                entity.getFirstName(),
                entity.getLastName(),
                entity.getEmail(),
                entity.getDocumentNumber(),
                entity.getCreatedAt()
        );
    }

    public static UserEntity toEntity(User user) {
        UserEntity entity = new UserEntity();
        entity.setId(user.getId());
        entity.setFirstName(user.getFirstName());
        entity.setLastName(user.getLastName());
        entity.setEmail(user.getEmail());
        entity.setDocumentNumber(user.getDocumentNumber());
        entity.setCreatedAt(user.getCreatedAt());
        return entity;
    }
}
