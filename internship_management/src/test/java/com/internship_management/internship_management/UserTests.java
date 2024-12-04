package com.internship_management.internship_management;

import com.internship_management.internship_management.controller.UserController;
import com.internship_management.internship_management.entities.User;
import com.internship_management.internship_management.enums.UserRole;
import com.internship_management.internship_management.repositories.UserRepository;
import com.internship_management.internship_management.services.UserService;
import com.internship_management.internship_management.dto.UserDTO;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import org.springframework.test.web.servlet.MockMvc;

//@WebMvcTest(UserController.class)
//@SpringBootTest
class UserTests {
    @Mock
    private UserService userService;

    @InjectMocks
    private UserController userController;

    @Mock
    private UserRepository userRepository;

    private MockMvc mockMvc;
    public UserTests() {
       // mockMvc = MockMvcBuilders.standaloneSetup(userController).build();
        // Initializing Mockito mocks
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testUserCreation() {
        User user = new User("test.student@student.htw-berlin.de", "password", UserRole.STUDENT);

        assertEquals("test.student@student.htw-berlin.de", user.getEmail());
        assertEquals("password", user.getPassword());
    }

    @Test
    void testUserCreationStudent() {
        UserDTO user = new UserDTO("test.student@student.htw-berlin.de", "password");

        assertEquals("test.student@student.htw-berlin.de", user.getEmail());
        assertEquals("password", user.getPassword());
    }

    @Test
    void testUserCreationStudentEmail(){
        UserDTO user = new UserDTO("test.student@student.htw-berlin.de", "password");
        assertEquals(UserRole.STUDENT, user.getUserRole());
    }

    @Test
    void testUserCreationSupervisorEmail(){
        UserDTO user = new UserDTO("test.student@htw-berlin.de", "password");
        assertEquals(UserRole.SUPERVISOR, user.getUserRole());
    }

    @Test
    void testUserCreationInvalidEmail(){
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new UserDTO("test@test.de", "password");
        });

        assertEquals("Bitte gib eine gültige HTW-Mailadresse an.", exception.getMessage());
    }

    /*
    @Test
    void testSuccessfulUserCreation() throws Exception {
        UserDTO userDTO = new UserDTO("test.student@student.htw-berlin.de", "password");
        when(userService.saveUser(userDTO)).thenReturn(userDTO);

        mockMvc.perform(post("/registration/{user_id}", 1)
                // content type of this request
                .contentType("application/json")
                // request body
                .content("{\"email\": \"test.student@student.htw-berlin.de\", \"password\": \"password\"}")
                // expected http status (201)
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.email").value("test.student@student.htw-berlin.de"))
                .andExpect(jsonPath("$.password").value("password"))

        );
    }
     */

    @Test
    void testUserCreation_UserAlreadyExists() throws IllegalAccessException {
        UserDTO userDTO = new UserDTO("test.student@student.htw-berlin.de", "password");
        when(userService.saveUser(userDTO)).thenThrow(new IllegalAccessException("User existiert  bereits. Bitte logge dich stattdessen ein, um auf deinen Account zuzugreifen."));

        Exception exception = assertThrows(IllegalAccessException.class, () -> {
            userController.createUser(userDTO);
        });

        assertEquals("User existiert  bereits. Bitte logge dich stattdessen ein, um auf deinen Account zuzugreifen.", exception.getMessage());
    }

    @Test
    void testGetAllUsers() throws IllegalAccessException {
        UserDTO userDTO1 = new UserDTO("student@student.htw-berlin.de", "password");
        UserDTO userDTO2 = new UserDTO("supervisor@htw-berlin.de", "password");
        userService.saveUser(userDTO1);
        userService.saveUser(userDTO2);

        userService.getAllUsers();

        List<UserDTO> userDTOs = userService.getAllUsers();
        System.out.println("Retrieved users: " + userDTOs);

        assertEquals("student@student.htw-berlin.de", userDTOs.get(0).getEmail());
        assertEquals("supervisor@htw-berlin.de", userDTOs.get(1).getEmail());
    }
}
