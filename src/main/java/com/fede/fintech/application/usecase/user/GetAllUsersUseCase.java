package com.fede.fintech.application.usecase.user;

import com.fede.fintech.application.port.in.user.GetAllUsersPort;
import com.fede.fintech.application.port.out.user.UserRepositoryPort;
import com.fede.fintech.domain.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GetAllUsersUseCase implements GetAllUsersPort {

    private final UserRepositoryPort userRepository;

    @Override
    public List<User> execute() {
        List<User> users = userRepository.findAll();

        return users;
    }
}
