package com.fede.fintech.application.usecase.user;

import com.fede.fintech.application.port.in.user.CreateUserPort;
import com.fede.fintech.application.port.out.user.UserRepositoryPort;
import com.fede.fintech.domain.exception.BusinessValidationException;
import com.fede.fintech.domain.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateUserUseCase implements CreateUserPort {

    private final UserRepositoryPort userRepository;

    @Override
    public User execute(String firstName, String lastName, String email, String documentNumber) {

        if (userRepository.existsByEmail(email)) {
            throw new BusinessValidationException("Email already exists");
        }

        if (userRepository.existsByDocumentNumber(documentNumber)) {
            throw new BusinessValidationException("Document number already exists");
        }

        return userRepository.save(User.create(firstName, lastName, email, documentNumber));
    }
}
