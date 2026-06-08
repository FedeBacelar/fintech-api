package com.fede.fintech.application.usecase.user;

import com.fede.fintech.application.port.out.user.UserRepositoryPort;
import com.fede.fintech.domain.model.User;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GetAllUsersUseCaseTest {

    @Mock
    private UserRepositoryPort userRepository;

    @InjectMocks
    private GetAllUsersUseCase useCase;

    @Test
    void getsAllUsers() {
        User firstUser = new User(1L, "Fede", "Perez", "fede@example.com", "30111222", LocalDateTime.now());
        User secondUser = new User(2L, "Ana", "Gomez", "ana@example.com", "40222333", LocalDateTime.now());
        when(userRepository.findAll()).thenReturn(List.of(firstUser, secondUser));

        List<User> users = useCase.execute();

        assertEquals(2, users.size());
        assertEquals("Ana", users.get(1).getFirstName());
    }
}
