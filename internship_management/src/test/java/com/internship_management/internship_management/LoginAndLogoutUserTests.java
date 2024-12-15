package com.internship_management.internship_management;


import com.internship_management.internship_management.controller.LoginAndLogoutUserController;
import com.internship_management.internship_management.dto.LoginRequestDTO;
import com.internship_management.internship_management.entities.User;
import com.internship_management.internship_management.enums.UserRole;
import com.internship_management.internship_management.repositories.UserRepository;
import com.internship_management.internship_management.services.UserService;
import jakarta.servlet.http.HttpSession;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.ResponseEntity;

import java.util.Optional;

import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;


@WebMvcTest(LoginAndLogoutUserController.class)
public class LoginAndLogoutUserTests {
    @MockBean
    private UserService userService;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private LoginAndLogoutUserController loginAndLogoutUserController;
    private HttpSession session;

    @BeforeEach
    void setUp() {
        userRepository = mock(UserRepository.class);
        session = mock(HttpSession.class);
        userService = new UserService(userRepository);
        loginAndLogoutUserController = new LoginAndLogoutUserController(userService);
    }

    @Test
    void testLoginUserSuccess() {
        // Setup
        LoginRequestDTO loginRequestDTO = new LoginRequestDTO("student@student.htw-berlin.de", "password123");
        User user = new User("student@student.htw-berlin.de", "password123", UserRole.STUDENT);

        when(userRepository.findByEmail("student@student.htw-berlin.de")).thenReturn(Optional.of(user));
        when(session.getAttribute("userRole")).thenReturn("STUDENT");

        // Action
        ResponseEntity<?> response = loginAndLogoutUserController.loginUser(loginRequestDTO, session);

        // Assert
        assertEquals(200, response.getStatusCodeValue());
        assertTrue(response.toString().contains("Rolle zugewiesen: STUDENT"));
    }

    @Test
    void testLoginUserNotFound() {
        // Setup
        LoginRequestDTO loginRequestDTO = new LoginRequestDTO("unknown@student.htw-berlin.de", "password123");
        when(userRepository.findByEmail("unknown@student.htw-berlin.de")).thenReturn(Optional.empty());

        // Action & Assert
        Exception exception = assertThrows(IllegalArgumentException.class, () -> userService.login(loginRequestDTO, session));
        assertEquals("Benutzer existiert nicht.", exception.getMessage());
    }

    @Test
    void testGetCurrentUserLoggedIn() {
        // Setup
        when(session.getAttribute("userEmail")).thenReturn("student@student.htw-berlin.de");
        when(session.getAttribute("userRole")).thenReturn("STUDENT");

        // Action
        ResponseEntity<?> response = loginAndLogoutUserController.getCurrentUser(session);

        // Assert
        assertEquals(200, response.getStatusCodeValue());
        assertTrue(response.toString().contains("Eingeloggt als: student@student.htw-berlin.de"));
    }

    @Test
    void testGetCurrentUserNotLoggedIn() {
        // Setup
        when(session.getAttribute("userEmail")).thenReturn(null);
        when(session.getAttribute("userRole")).thenReturn(null);

        // Action
        ResponseEntity<?> response = loginAndLogoutUserController.getCurrentUser(session);

        // Assert
        assertEquals(401, response.getStatusCodeValue());
        assertEquals("Kein Benutzer ist eingeloggt.", response.getBody());
    }

    @Test
    void testLogoutUser() {
        // Action
        ResponseEntity<?> response = loginAndLogoutUserController.logoutUser(session);

        // Assert
        assertEquals(200, response.getStatusCodeValue());
        assertTrue(response.toString().contains("Abmeldung erfolgreich. Sitzung beendet."));
    }
}
