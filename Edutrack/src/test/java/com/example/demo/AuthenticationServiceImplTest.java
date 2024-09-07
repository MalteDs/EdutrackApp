package com.example.demo.services.impl;

import com.example.demo.model.User;
import com.example.demo.repositories.AuthenticationRepository;
import com.example.demo.services.interfaces.AuthenticationService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

class AuthenticationServiceImplTest {

    @Mock
    private AuthenticationRepository authenticationRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private AuthenticationServiceImpl authenticationService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testRegisterUser() {
        // Arrange
        String username = "testuser";
        String password = "testpassword";
        String encodedPassword = "encodedpassword";

        when(passwordEncoder.encode(anyString())).thenReturn(encodedPassword);
        when(authenticationRepository.save(any(User.class))).thenReturn(new User());

        // Act
        authenticationService.registerUser(username, password);

        // Assert
        verify(passwordEncoder, times(1)).encode(password);
        verify(authenticationRepository, times(1)).save(any(User.class));
    }

    @Test
    void testRegisterUserWithEmptyUsername() {
        // Arrange
        String username = "";
        String password = "testpassword";

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            authenticationService.registerUser(username, password);
        });
        assertEquals("Username cannot be null or empty", exception.getMessage());

        verify(passwordEncoder, never()).encode(anyString());
        verify(authenticationRepository, never()).save(any(User.class));
    }

    @Test
    void testRegisterUserWithEmptyPassword() {
        // Arrange
        String username = "testuser";
        String password = "";

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            authenticationService.registerUser(username, password);
        });
        assertEquals("Password cannot be null or empty", exception.getMessage());

        verify(passwordEncoder, never()).encode(anyString());
        verify(authenticationRepository, never()).save(any(User.class));
    }

    @Test
    void testRegisterUserWithNullUsername() {
        // Arrange
        String username = null;
        String password = "testpassword";

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            authenticationService.registerUser(username, password);
        });
        assertEquals("Username cannot be null or empty", exception.getMessage());

        verify(passwordEncoder, never()).encode(anyString());
        verify(authenticationRepository, never()).save(any(User.class));
    }

    @Test
    void testRegisterUserWithNullPassword() {
        // Arrange
        String username = "testuser";
        String password = null;

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            authenticationService.registerUser(username, password);
        });
        assertEquals("Password cannot be null or empty", exception.getMessage());

        verify(passwordEncoder, never()).encode(anyString());
        verify(authenticationRepository, never()).save(any(User.class));
    }

    @Test
    void testRegisterUserWithExistingUsername() {
        // Arrange
        String username = "existinguser";
        String password = "testpassword";
        String encodedPassword = "encodedpassword";

        when(passwordEncoder.encode(anyString())).thenReturn(encodedPassword);
        when(authenticationRepository.findByUsername(username)).thenReturn(new User());

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            authenticationService.registerUser(username, password);
        });
        assertEquals("Username already exists", exception.getMessage());

        verify(passwordEncoder, never()).encode(anyString());
        verify(authenticationRepository, never()).save(any(User.class));
    }
}