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



		@Mock
		private HttpSession session;

		@InjectMocks
		private LoginUserController loginUserController;

		@BeforeEach
		void setUp() {
			MockitoAnnotations.openMocks(this);
		}

		/**
		 * Testet einen erfolgreichen Login im Controller
		 */
		@Test
		void testLoginUser_Success_Controller() {
			// Arrange
			LoginRequestDTO loginRequest = new LoginRequestDTO("student@student.htw-berlin.de", "password123");
			when(userService.login(loginRequest, session)).thenReturn("Erfolgreich eingeloggt!");
			when(session.getAttribute("userRole")).thenReturn("STUDENT");

			// Act
			ResponseEntity<?> response = loginUserController.loginUser(loginRequest, session);

			// Assert
			assertEquals(HttpStatus.OK.value(), response.getStatusCodeValue());
			assertEquals("Erfolgreich eingeloggt! Rolle zugewiesen: STUDENT", response.getBody());
		}

		/**
		 * Testet einen Login-Versuch mit falschen Anmeldedaten im Controller
		 */
		@Test
		void testLoginUser_InvalidCredentials_Controller() {
			// Arrange
			LoginRequestDTO loginRequest = new LoginRequestDTO("student@student.htw-berlin.de", "wrongpassword");
			when(userService.login(loginRequest, session))
					.thenThrow(new IllegalArgumentException("Ungültige Anmeldedaten"));

			// Act
			ResponseEntity<?> response = loginUserController.loginUser(loginRequest, session);

			// Assert
			assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatusCodeValue());
			assertEquals("Ungültige Anmeldedaten", response.getBody());
		}

		/**
		 * Testet den Logout im Controller
		 */
		@Test
		void testLogoutUser_Controller() {
			// Act
			ResponseEntity<?> response = loginUserController.logoutUser(session);

			// Assert
			assertEquals(HttpStatus.OK.value(), response.getStatusCodeValue());
			assertEquals("Abmeldung erfolgreich. Sitzung beendet.", response.getBody());
		}

		/**
		 * Testet einen erfolgreichen Login im Service
		 */
		@Test
		void testLoginUser_Success_Service() {
			// Arrange
			LoginRequestDTO loginRequest = new LoginRequestDTO("student@student.htw-berlin.de", "password123");
			LoginResponseDTO loginResponse = new LoginResponseDTO(
					"student@student.htw-berlin.de",
					"STUDENT",
					"Login erfolgreich!"
			);
			when(userService.authenticateUser(loginRequest)).thenReturn(loginResponse);

			// Act
			String result = userService.login(loginRequest, session);

			// Assert
			assertEquals("Erfolgreich eingeloggt! Die Sitzung wird hergestellt für: student@student.htw-berlin.de", result);
		}

		/**
		 * Testet einen fehlgeschlagenen Login im Service
		 */
		@Test
		void testLoginUser_InvalidCredentials_Service() {
			// Arrange
			LoginRequestDTO loginRequest = new LoginRequestDTO("student@student.htw-berlin.de", "wrongpassword");
			when(userService.authenticateUser(loginRequest))
					.thenThrow(new IllegalArgumentException("Ungültige Anmeldedaten"));

			// Act & Assert
			IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () ->
					userService.login(loginRequest, session));
			assertEquals("Ungültige Anmeldedaten", exception.getMessage());
		}

		/**
		 * Testet die Session-Erstellung im Service
		 */
		@Test
		void testCreateSession_Service() {
			// Arrange
			LoginResponseDTO loginResponse = new LoginResponseDTO(
					"student@student.htw-berlin.de",
					"STUDENT",
					"Login erfolgreich!"
			);

			// Act
			userService.createSession(session, loginResponse);

			// Assert
			assertEquals("student@student.htw-berlin.de", session.getAttribute("userEmail"));
			assertEquals("STUDENT", session.getAttribute("userRole"));
		}

		/**
		 * Testet den Logout im Service
		 */
		@Test
		void testLogoutUser_Service() {
			// Act
			userService.logout(session);

			// Assert
			assertDoesNotThrow(() -> session.invalidate());
		}

	}

