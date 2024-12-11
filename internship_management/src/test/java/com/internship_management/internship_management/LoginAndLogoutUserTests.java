package com.internship_management.internship_management;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.internship_management.internship_management.controller.LoginAndLogoutUserController;
import com.internship_management.internship_management.dto.LoginRequestDTO;
import com.internship_management.internship_management.services.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(LoginAndLogoutUserController.class)
public class LoginAndLogoutUserTests {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UserService userService;

    private ObjectMapper objectMapper;

    @BeforeEach
    public void setUp() {
        objectMapper = new ObjectMapper();
    }

    @Test
    public void testLoginUser_Success() throws Exception {
        LoginRequestDTO loginRequest = new LoginRequestDTO("student@htw-berlin.de", "password123");

        Mockito.when(userService.login(any(), any())).thenReturn("Erfolgreich eingeloggt! Rolle zugewiesen: STUDENT");

        mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(loginRequest)))
                .andExpect(status().isOk())
                .andExpect(content().string("Erfolgreich eingeloggt! Rolle zugewiesen: STUDENT"));
    }

    @Test
    public void testLoginUser_Failure_InvalidPassword() throws Exception {
        LoginRequestDTO loginRequest = new LoginRequestDTO("student@htw-berlin.de", "wrongPassword");

        Mockito.when(userService.login(any(), any())).thenThrow(new IllegalArgumentException("Ungültiges Passwort."));

        mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(loginRequest)))
                .andExpect(status().isBadRequest())
                .andExpect(content().string("Ungültiges Passwort."));
    }

    @Test
    public void testLoginUser_Failure_UserNotFound() throws Exception {
        LoginRequestDTO loginRequest = new LoginRequestDTO("unknown@htw-berlin.de", "password123");

        Mockito.when(userService.login(any(), any())).thenThrow(new IllegalArgumentException("Benutzer existiert nicht."));

        mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(loginRequest)))
                .andExpect(status().isBadRequest())
                .andExpect(content().string("Benutzer existiert nicht."));
    }

    @Test
    public void testGetCurrentUser_Success() throws Exception {
        MockHttpSession mockSession = new MockHttpSession();
        mockSession.setAttribute("userEmail", "student@htw-berlin.de");
        mockSession.setAttribute("userRole", "STUDENT");

        mockMvc.perform(get("/api/auth/currentUser")
                        .session(mockSession))
                .andExpect(status().isOk())
                .andExpect(content().string("Eingeloggt als: student@htw-berlin.de, Rolle: STUDENT"));
    }

    @Test
    public void testGetCurrentUser_Failure_NotLoggedIn() throws Exception {
        MockHttpSession mockSession = new MockHttpSession();

        mockMvc.perform(get("/api/auth/currentUser")
                        .session(mockSession))
                .andExpect(status().isUnauthorized())
                .andExpect(content().string("Kein Benutzer ist eingeloggt."));
    }

    @Test
    public void testLogoutUser_Success() throws Exception {
        MockHttpSession mockSession = new MockHttpSession();
        mockSession.setAttribute("userEmail", "student@htw-berlin.de");
        mockSession.setAttribute("userRole", "STUDENT");

        Mockito.doNothing().when(userService).logout(any());

        mockMvc.perform(post("/api/auth/logout")
                        .session(mockSession))
                .andExpect(status().isOk())
                .andExpect(content().string("Abmeldung erfolgreich. Sitzung beendet."));
    }
}