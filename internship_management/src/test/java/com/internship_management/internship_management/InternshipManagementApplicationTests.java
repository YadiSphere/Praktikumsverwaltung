package com.internship_management.internship_management;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import applicationForm.controller.ApplicationFormController;
import applicationForm.entities.ApplicationForm;
import applicationForm.entities.User;
import applicationForm.enums.ApplicationStatus;
import applicationForm.repositories.ApplicationFormRepository;
import applicationForm.services.ApplicationFormService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

@SpringBootTest
class InternshipManagementApplicationTests {

	@Test
	void contextLoads() {
	}
	// Service- und Controller-Mocks
	@Mock
	private ApplicationFormRepository applicationFormRepository;

	@Mock
	private ApplicationFormService applicationFormService;

	@InjectMocks
	private ApplicationFormController applicationFormController;

	private MockMvc mockMvc;

	@BeforeEach
	void setup() {
		// Initialisiere Mocks und MockMvc
		MockitoAnnotations.openMocks(this);
		mockMvc = MockMvcBuilders.standaloneSetup(applicationFormController).build();
	}

	// --- Service-Tests ---
	@Test
	void serviceShouldReturnStatusWhenFormExists() {
		// Arrange
		ApplicationForm mockForm = new ApplicationForm();
		mockForm.setId(1L);
		mockForm.setUser(new User(2L));
		mockForm.setApplicationStatus(ApplicationStatus.ACCEPTED);

		when(applicationFormRepository.findByApplicationFormId(1L)).thenReturn(mockForm);

		// Act
		String status = applicationFormService.getApplicationStatus(1L, 2L);

		// Assert
		assertEquals("ACCEPTED", status);
	}

	@Test
	void serviceShouldThrowExceptionWhenFormNotFound() {
		// Arrange
		when(applicationFormRepository.findByApplicationFormId(1L)).thenReturn(null);

		// Act & Assert
		IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () ->
				applicationFormService.getApplicationStatus(1L, 2L)
		);
		assertEquals("Application form not found", exception.getMessage());
	}

	@Test
	void serviceShouldThrowExceptionWhenUserIsInvalid() {
		// Arrange
		ApplicationForm mockForm = new ApplicationForm();
		mockForm.setId(1L);
		mockForm.setUser(new User(3L)); // Ungültiger Benutzer

		when(applicationFormRepository.findByApplicationFormId(1L)).thenReturn(mockForm);

		// Act & Assert
		IllegalStateException exception = assertThrows(IllegalStateException.class, () ->
				applicationFormService.getApplicationStatus(1L, 2L)
		);
		assertEquals("This application form does not belong to the user", exception.getMessage());
	}

	// --- Controller-Tests ---
	@Test
	void controllerShouldReturnOkWhenServiceSucceeds() throws Exception {
		// Arrange
		when(applicationFormService.getApplicationStatus(1L, 2L)).thenReturn("APPROVED");

		// Act & Assert
		mockMvc.perform(get("/1/status").param("userId", "2"))
				.andExpect(status().isOk())
				.andExpect(content().string("APPROVED"));
	}

	@Test
	void controllerShouldReturnNotFoundWhenFormIsMissing() throws Exception {
		// Arrange
		when(applicationFormService.getApplicationStatus(1L, 2L))
				.thenThrow(new IllegalArgumentException("Application form not found"));

		// Act & Assert
		mockMvc.perform(get("/1/status").param("userId", "2"))
				.andExpect(status().isNotFound())
				.andExpect(content().string("Application form not found"));
	}

	@Test
	void controllerShouldReturnForbiddenWhenUserIsInvalid() throws Exception {
		// Arrange
		when(applicationFormService.getApplicationStatus(1L, 2L))
				.thenThrow(new IllegalStateException("This application form does not belong to the user"));

		// Act & Assert
		mockMvc.perform(get("/1/status").param("userId", "2"))
				.andExpect(status().isForbidden())
				.andExpect(content().string("This application form does not belong to the user"));
	}

	@Test
	void controllerShouldReturnInternalServerErrorForUnexpectedErrors() throws Exception {
		// Arrange
		when(applicationFormService.getApplicationStatus(1L, 2L))
				.thenThrow(new RuntimeException("Unexpected error"));

		// Act & Assert
		mockMvc.perform(get("/1/status").param("userId", "2"))
				.andExpect(status().isInternalServerError())
				.andExpect(content().string("Internal server error"));
	}
}


