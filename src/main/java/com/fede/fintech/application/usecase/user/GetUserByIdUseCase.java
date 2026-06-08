package com.fede.fintech.application.usecase.user;

import com.fede.fintech.application.port.in.user.GetUserByIdPort;
import com.fede.fintech.application.port.out.user.UserRepositoryPort;
import com.fede.fintech.domain.exception.UserNotFoundException;
import com.fede.fintech.domain.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class GetUserByIdUseCase implements GetUserByIdPort {

    private final UserRepositoryPort userRepository;

    @Override
    public User execute(Long id) {
        Optional<User> user = userRepository.findById(id);

        return user.orElseThrow(() -> new UserNotFoundException(id));
    }
}
