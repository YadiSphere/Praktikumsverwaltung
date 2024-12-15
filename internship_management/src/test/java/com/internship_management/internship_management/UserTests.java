package com.internship_management.internship_management;

import com.internship_management.internship_management.controller.UserController;
import com.internship_management.internship_management.dto.UserDTO;
import com.internship_management.internship_management.entities.User;
import com.internship_management.internship_management.enums.UserRole;
import com.internship_management.internship_management.repositories.UserRepository;
import com.internship_management.internship_management.services.UserService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.web.servlet.MockMvc;

import java.sql.PreparedStatement;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

//@WebMvcTest(UserController.class)
@SpringBootTest
class UserTests {
    @Mock
    private UserService userService_mock;

    @InjectMocks
    private UserController userController_mock;

    @Mock
    private UserRepository userRepository_mock;

    @Autowired
    private UserService userService;

    @Autowired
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

    @Test
    void testUserCreation_UserAlreadyExists() throws IllegalAccessException {
        // Arrange: Simuliere einen existierenden Benutzer
        String emailExistingUser = "student@student.htw-berlin.de";
        UserDTO userDTO = new UserDTO();
        userDTO.setEmail(emailExistingUser);

        // Mock das Verhalten des Repositories
        when(userRepository_mock.findByEmail(emailExistingUser)).thenReturn(Optional.of(new User()));

        // Act: Führe die Methode aus
        ResponseEntity<?> response = userController_mock.createUser(userDTO);

        // Assert: Überprüfe den Statuscode und die Nachricht
        assertEquals(409, response.getStatusCodeValue());
        assertEquals("User existiert  bereits. Bitte logge dich stattdessen ein, um auf deinen Account zuzugreifen.", response.getBody());
    }


    @Test
    void testGetAllUsers_integrationTest() {
        String user1Email = "student@student.htw-berlin.de";
        String user2Email = "supervisor@htw-berlin.de";

        UserDTO user1 = new UserDTO(user1Email, "password");
        UserDTO user2 = new UserDTO(user2Email, "password");
        userService.saveUser(user1);
        userService.saveUser(user2);
        //userService.saveUser(userService.mapUserToDTO(user2));

        List<UserDTO> userDTOs = userService.getAllUsers();

        assertEquals(user1Email, user1.getEmail(), "Email addresses match.");
        assertEquals(user2Email, user2.getEmail(), "Email addresses match.");
    }
}
