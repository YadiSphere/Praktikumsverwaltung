package com.internship_management.internship_management;
import com.internship_management.internship_management.dto.LoginRequestDTO;
import com.internship_management.internship_management.dto.LoginResponseDTO;
import com.internship_management.internship_management.entities.User;
import com.internship_management.internship_management.enums.UserRole;
import com.internship_management.internship_management.repositories.UserRepository;
import com.internship_management.internship_management.services.LoginAndLogoutService;
import com.vaadin.flow.server.VaadinSession;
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
public class LoginAndLogoutServiceTests {

        @Mock
        private UserRepository userRepository;

        @InjectMocks
        private LoginAndLogoutService loginAndLogoutService;

        @Mock
        private VaadinSession mockSession; // Direkt mocken, um NullPointerExceptions zu vermeiden

        private LoginRequestDTO validLoginRequest;
        private LoginRequestDTO invalidPasswordRequest;
        private LoginRequestDTO nonExistentUserRequest;
        private User testUser;

        @BeforeEach
        void setUp() {
            // Test-User konfigurieren
            testUser = new User();
            testUser.setUserId(1L);
            testUser.setEmail("sophia@student.htw-berlin.de");
            testUser.setPassword("arli");
            testUser.setRole(UserRole.STUDENT);

            validLoginRequest = new LoginRequestDTO("sophia@student.htw-berlin.de", "arli");
            invalidPasswordRequest = new LoginRequestDTO("sophia@student.htw-berlin.de", "wrong-password");
            nonExistentUserRequest = new LoginRequestDTO("paula@student.htw-berlin.de", "meerschweinchen");

            // VaadinSession mocken
            VaadinSession.setCurrent(mockSession);
        }

        @Test
        void testLogin_Success() {
            when(userRepository.findByEmail("sophia@student.htw-berlin.de")).thenReturn(Optional.of(testUser));

            LoginResponseDTO response = loginAndLogoutService.login(validLoginRequest);

            assertThat(response).isNotNull();
            assertThat(response.getEmail()).isEqualTo("sophia@student.htw-berlin.de");
            assertThat(response.getRole()).isEqualTo("STUDENT");
            assertThat(response.getUserId()).isEqualTo(1L);

            verify(userRepository, times(1)).findByEmail("sophia@student.htw-berlin.de");
            verify(mockSession, times(1)).setAttribute(eq("userId"), eq(1L));
            verify(mockSession, times(1)).setAttribute(eq("role"), eq(UserRole.STUDENT));
        }

        @Test
        void testLogin_Fails_WrongPassword() {
            when(userRepository.findByEmail("sophia@student.htw-berlin.de")).thenReturn(Optional.of(testUser));

            assertThatThrownBy(() -> loginAndLogoutService.login(invalidPasswordRequest))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("Ungültiges Passwort.");

            verify(userRepository, times(1)).findByEmail("sophia@student.htw-berlin.de");
            verifyNoInteractions(mockSession); // Die Session sollte nicht gesetzt werden
        }

        @Test
        void testLogin_Fails_UserNotFound() {
            when(userRepository.findByEmail("paula@student.htw-berlin.de")).thenReturn(Optional.empty());

            assertThatThrownBy(() -> loginAndLogoutService.login(nonExistentUserRequest))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("Benutzer existiert nicht.");

            verify(userRepository, times(1)).findByEmail("paula@student.htw-berlin.de");
            verifyNoInteractions(mockSession); // Die Session sollte nicht gesetzt werden
        }

        @Test
        void testAuthenticateUser_Success() {
            when(userRepository.findByEmail("sophia@student.htw-berlin.de")).thenReturn(Optional.of(testUser));

            User authenticatedUser = loginAndLogoutService.authenticateUser(validLoginRequest);

            assertThat(authenticatedUser).isNotNull();
            assertThat(authenticatedUser.getEmail()).isEqualTo("sophia@student.htw-berlin.de");
        }

        @Test
        void testAuthenticateUser_Fails_WrongPassword() {
            when(userRepository.findByEmail("sophia@student.htw-berlin.de")).thenReturn(Optional.of(testUser));

            assertThatThrownBy(() -> loginAndLogoutService.authenticateUser(invalidPasswordRequest))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("Ungültiges Passwort.");
        }

        @Test
        void testAuthenticateUser_Fails_UserNotFound() {
            when(userRepository.findByEmail("paula@student.htw-berlin.de")).thenReturn(Optional.empty());

            assertThatThrownBy(() -> loginAndLogoutService.authenticateUser(nonExistentUserRequest))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("Benutzer existiert nicht.");
        }

        @Test
        void testLogout_Success() {
            loginAndLogoutService.logout();

            verify(mockSession, times(1)).close();
        }
    }
