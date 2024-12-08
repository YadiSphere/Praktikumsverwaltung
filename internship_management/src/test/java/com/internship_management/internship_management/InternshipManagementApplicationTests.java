package com.internship_management.internship_management;

import com.internship_management.internship_management.Controllers.LoginUserController;
import com.internship_management.internship_management.Controllers.UserController;
import com.internship_management.internship_management.Entities.User;
import com.internship_management.internship_management.Enums.UserRole;
import com.internship_management.internship_management.Repositories.UserRepository;
import com.internship_management.internship_management.Services.UserService;
import com.internship_management.internship_management.dto.LoginRequestDTO;
import com.internship_management.internship_management.dto.LoginResponseDTO;
import com.internship_management.internship_management.dto.UserDTO;
import jakarta.servlet.http.HttpSession;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@SpringBootTest
class InternshipManagementApplicationTests {

	@Test
	void testUserCreation() {
		User user = new User("test.student@student.htw-berlin.de", "password", UserRole.STUDENT);

		assertEquals("test.student@student.htw-berlin.de", user.getEmail());
		assertEquals("password", user.getPassword());
		assertEquals(UserRole.STUDENT, user.getUserRole());
	}

	@Test
	void testUserCreationStudent() {
		UserDTO user = new UserDTO("test.student@student.htw-berlin.de", "password");

		assertEquals("test.student@student.htw-berlin.de", user.getEmail());
		assertEquals("password", user.getPassword());
		assertEquals(UserRole.STUDENT, user.getUserRole());
	}

	@Test
	void testUserCreationStudentEmail() {
		UserDTO user = new UserDTO("test.student@student.htw-berlin.de", "password");
		assertEquals(UserRole.STUDENT, user.getUserRole());
	}

	@Test
	void testUserCreationSupervisorEmail() {
		UserDTO user = new UserDTO("test.student@htw-berlin.de", "password");
		assertEquals(UserRole.SUPERVISOR, user.getUserRole());
	}

	@Test
	void testUserCreationInvalidEmail() {
		Exception exception = assertThrows(IllegalAccessException.class, () -> {
			UserDTO user = new UserDTO("test@test.de", "password");
		});

		assertEquals("Bitte gib eine gültige HTW-Mailadresse an.", exception.getMessage());
	}

	@Mock
	private UserService userService;

	@Mock
	private UserRepository userRepository;

	@InjectMocks
	private UserController userController;

	@Test
	void testSucessfulUserCreation() {
		UserDTO userDTO = new UserDTO("test.student@student.htw-berlin.de", "password");
		when(userService.saveUser(userDTO)).thenReturn(userDTO);
		ResponseEntity<?> response = userController.createUser(userDTO);

		assertEquals(HttpStatus.CREATED, response.getStatusCode());
		assertEquals(userDTO, response.getBody());
	}

	@Test
	void testUserCreation_UserAlreadyExists() {
		UserDTO userDTO = new UserDTO("test.student@student.htw-berlin.de", "password");
		when(userService.saveUser(userDTO)).thenThrow(new IllegalAccessException("User existiert  bereits. Bitte logge dich stattdessen ein, um auf deinen Account zuzugreifen."));

		Exception exception = assertThrows(IllegalAccessException.class, () -> {
			userController.createUser(userDTO);
		});

		assertEquals("User existiert  bereits. Bitte logge dich stattdessen ein, um auf deinen Account zuzugreifen.", exception.getMessage());
	}


	@Test
	void testSavingUser_Sucessful() {
		UserDTO userDTO = new UserDTO("test.student@student.htw-berlin.de", "password");
		User user = new User("test.student@student.htw-berlin.de", "password", UserRole.STUDENT);
		when(userRepository.save(user)).thenReturn(user);

		UserDTO savedUser = userService.saveUser(userDTO);
		assertEquals(userDTO.getEmail(), savedUser.getEmail());
		assertEquals(userDTO.getPassword(), savedUser.getPassword());
	}

	@Test
	void testGetAllUser() {
		List<User> users = List.of(
				new User("student@student.htw-berlin.de", "password", UserRole.STUDENT),
				new User("supervisor@htw-berlin.de", "password", UserRole.SUPERVISOR)
		);

		when(userRepository.findAll()).thenReturn(users);

		List<UserDTO> userDTOs = userService.getAllAppUsers();
		assertEquals(2, userDTOs.size());
		assertEquals("student@student.htw-berlin.de", userDTOs.get(0).getEmail());
	}

	@Autowired
	private UserRepository userRepository2;

	@Test
	void testGetUserByEmail() {
		User user = new User("test@student.htw-berlin.de", "password", UserRole.STUDENT);
		userRepository2.save(user);

		Optional<User> userFound = userRepository2.findByEmail("test@student.htw-berlin.de");
		assertTrue(userFound.isPresent());
		assertEquals(user.getEmail(), userFound.get().getEmail());
	}




	private LoginUserController loginUserController;
	private HttpSession session;

	@BeforeEach
	void setUp() {
		userRepository = mock(UserRepository.class);
		session = mock(HttpSession.class);
		userService = new UserService(userRepository);
		loginUserController = new LoginUserController(userService);
	}

	@Test
	void testLoginUserSuccess() {
		// Setup
		LoginRequestDTO loginRequestDTO = new LoginRequestDTO("student@student.htw-berlin.de", "password123");
		User user = new User("student@student.htw-berlin.de", "password123", UserRole.STUDENT);

		when(userRepository.findByEmail("student@student.htw-berlin.de")).thenReturn(Optional.of(user));
		when(session.getAttribute("userRole")).thenReturn("STUDENT");

		// Action
		ResponseEntity<?> response = loginUserController.loginUser(loginRequestDTO, session);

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
		ResponseEntity<?> response = loginUserController.getCurrentUser(session);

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
		ResponseEntity<?> response = loginUserController.getCurrentUser(session);

		// Assert
		assertEquals(401, response.getStatusCodeValue());
		assertEquals("Kein Benutzer ist eingeloggt.", response.getBody());
	}

	@Test
	void testLogoutUser() {
		// Action
		ResponseEntity<?> response = loginUserController.logoutUser(session);

		// Assert
		assertEquals(200, response.getStatusCodeValue());
		assertTrue(response.toString().contains("Abmeldung erfolgreich. Sitzung beendet."));
	}
}