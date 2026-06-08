package com.fede.fintech.application.usecase.user;

import com.fede.fintech.application.port.out.user.UserRepositoryPort;
import com.fede.fintech.domain.exception.BusinessValidationException;
import com.fede.fintech.domain.model.User;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CreateUserUseCaseTest {
    @Mock
    private UserRepositoryPort userRepository;
    @InjectMocks
    private CreateUserUseCase useCase;

    @Test
    void createsUserSuccessfully() {
        when(userRepository.save(any(User.class))).thenAnswer(invocation -> invocation.getArgument(0));

        User user = useCase.execute("Federico", "Perez", "fede@example.com", "30111222");

        assertEquals("Federico", user.getFirstName());
        verify(userRepository).save(any(User.class));
    }

    @Test
    void failsWhenEmailAlreadyExists() {
        when(userRepository.existsByEmail("fede@example.com")).thenReturn(true);

        assertThrows(BusinessValidationException.class,
                () -> useCase.execute("Federico", "Perez", "fede@example.com", "30111222"));
    }
}
