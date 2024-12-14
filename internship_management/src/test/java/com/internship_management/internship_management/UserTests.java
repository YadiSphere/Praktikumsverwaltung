package com.internship_management.internship_management;

import com.internship_management.internship_management.controller.UserController;
import com.internship_management.internship_management.dto.UserDTO;
import com.internship_management.internship_management.entities.User;
import com.internship_management.internship_management.enums.UserRole;
import com.internship_management.internship_management.repositories.UserRepository;
import com.internship_management.internship_management.services.UserService;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import java.sql.PreparedStatement;
import java.util.List;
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
    void testUserCreation_UserAlreadyExists() {
        UserDTO userDTO = new UserDTO("test.student@student.htw-berlin.de", "password");
        when(userService_mock.saveUser(userDTO)).thenThrow(new IllegalStateException("User existiert  bereits. Bitte logge dich stattdessen ein, um auf deinen Account zuzugreifen."));

        Exception exception = assertThrows(IllegalStateException.class, () -> {
            userController_mock.createUser(userDTO);
        });

        assertEquals("User existiert  bereits. Bitte logge dich stattdessen ein, um auf deinen Account zuzugreifen.", exception.getMessage());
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
