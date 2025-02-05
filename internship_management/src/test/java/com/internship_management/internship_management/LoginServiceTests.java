package com.internship_management.internship_management;
import com.internship_management.internship_management.dto.LoginRequestDTO;
import com.internship_management.internship_management.dto.LoginResponseDTO;
import com.internship_management.internship_management.dto.UserDTO;
import com.internship_management.internship_management.entities.User;
import com.internship_management.internship_management.enums.UserRole;
import com.internship_management.internship_management.repositories.UserRepository;
import com.internship_management.internship_management.services.LoginService;
import com.internship_management.internship_management.services.UserService;
import com.vaadin.flow.server.VaadinSession;
import jakarta.servlet.http.HttpSession;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class LoginServiceTests {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private LoginService loginService;

    @Mock
    private HttpSession mockSession; // Mock für HttpSession

    private LoginRequestDTO validLoginRequest;
    private LoginRequestDTO invalidPasswordRequest;
    private LoginRequestDTO nonExistentUserRequest;
    private User testUser;

    @BeforeEach
    void setUp() {

        testUser = new User();
        testUser.setUserId(1L);
        testUser.setEmail("sophia@student.htw-berlin.de");
        testUser.setPassword("arli");
        testUser.setRole(UserRole.STUDENT);

        validLoginRequest = new LoginRequestDTO("sophia@student.htw-berlin.de", "arli");
        invalidPasswordRequest = new LoginRequestDTO("sophia@student.htw-berlin.de", "wrong-password");
        nonExistentUserRequest = new LoginRequestDTO("paula@student.htw-berlin.de", "meerschweinchen");
    }

    @Test
    void testLogin_Success() {

        when(userRepository.findByEmail("sophia@student.htw-berlin.de")).thenReturn(Optional.of(testUser));

        LoginResponseDTO response = loginService.login(validLoginRequest, mockSession);

        assertThat(response).isNotNull();
        assertThat(response.getEmail()).isEqualTo("sophia@student.htw-berlin.de");
        assertThat(response.getRole()).isEqualTo("STUDENT");
        assertThat(response.getUserId()).isEqualTo(1L);

        verify(userRepository, times(1)).findByEmail("sophia@student.htw-berlin.de");
        verify(mockSession, times(1)).setAttribute("userId", 1L);
        verify(mockSession, times(1)).setAttribute("userEmail", "sophia@student.htw-berlin.de");
    }

    @Test
    void testLogin_Fails_WrongPassword() {

        when(userRepository.findByEmail("sophia@student.htw-berlin.de")).thenReturn(Optional.of(testUser));

        assertThatThrownBy(() -> loginService.login(invalidPasswordRequest, mockSession))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Ungültiges Passwort.");

        verify(userRepository, times(1)).findByEmail("sophia@student.htw-berlin.de");
        verifyNoInteractions(mockSession);
    }

    @Test
    void testLogin_Fails_UserNotFound() {

        when(userRepository.findByEmail("paula@student.htw-berlin.de")).thenReturn(Optional.empty());

        assertThatThrownBy(() -> loginService.login(nonExistentUserRequest, mockSession))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Benutzer existiert nicht.");

        verify(userRepository, times(1)).findByEmail("paula@student.htw-berlin.de");

        verifyNoInteractions(mockSession);
    }

    @Test
    void testAuthenticateUser_Success() {

        when(userRepository.findByEmail("sophia@student.htw-berlin.de")).thenReturn(Optional.of(testUser));

        User authenticatedUser = loginService.authenticateUser(validLoginRequest);

        assertThat(authenticatedUser).isNotNull();
        assertThat(authenticatedUser.getEmail()).isEqualTo("sophia@student.htw-berlin.de");
    }

    @Test
    void testAuthenticateUser_Fails_WrongPassword() {
        when(userRepository.findByEmail("sophia@student.htw-berlin.de")).thenReturn(Optional.of(testUser));

        assertThatThrownBy(() -> loginService.authenticateUser(invalidPasswordRequest))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Ungültiges Passwort.");
    }

    @Test
    void testAuthenticateUser_Fails_UserNotFound() {
        when(userRepository.findByEmail("paula@student.htw-berlin.de")).thenReturn(Optional.empty());

        assertThatThrownBy(() -> loginService.authenticateUser(nonExistentUserRequest))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Benutzer existiert nicht.");
    }
}