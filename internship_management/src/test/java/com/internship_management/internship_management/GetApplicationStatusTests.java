package com.internship_management.internship_management;

import com.internship_management.internship_management.entities.ApplicationForm;
import com.internship_management.internship_management.entities.User;
import com.internship_management.internship_management.enums.ApplicationStatus;
import com.internship_management.internship_management.repositories.ApplicationFormRepository;
import com.internship_management.internship_management.services.ApplicationFormService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;


public class GetApplicationStatusTests {
        @Mock
        private ApplicationFormRepository applicationFormRepository;

        @InjectMocks
        private ApplicationFormService applicationFormService;

        private User testUser;
        private ApplicationForm testApplicationForm;

        @BeforeEach
        void setUp() {
            MockitoAnnotations.openMocks(this);

            // Setup test user
            testUser = new User();
            testUser.setUserId(1L);
            testUser.setEmail("test@example.com");
            testUser.setPassword("password");

            // Setup test application form
            testApplicationForm = new ApplicationForm();
            testApplicationForm.setApplicationId(1L);
            testApplicationForm.setUser(testUser);

        }

    @Test
    void getApplicationStatus_allEnumValues() {
        for (ApplicationStatus status : ApplicationStatus.values()) {
            // Set the status for the application form
            testApplicationForm.setStatus(status);

            // Mock repository behavior
            when(applicationFormRepository.findById(1L)).thenReturn(Optional.of(testApplicationForm));

            // Call the method
            String result = applicationFormService.getApplicationStatus(1L, 1L);

            // Assert that the result matches the status name
            assertEquals(status.name(), result, "Statusabweichung für " + status);

            // Verify the repository interaction
            verify(applicationFormRepository, times(1)).findById(1L);

            // Reset the mock to avoid side effects in the next loop iteration
            reset(applicationFormRepository);
        }
    }



        @Test
        void getApplicationStatus_applicationFormNotFound() {
            // Mock repository behavior
            when(applicationFormRepository.findById(1L)).thenReturn(Optional.empty());

            // Call the method and expect exception
            IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () ->
                    applicationFormService.getApplicationStatus(1L, 1L));

            // Assertions
            assertEquals("Antragsformular wurde nicht gefunden.", exception.getMessage());
            verify(applicationFormRepository, times(1)).findById(1L);
        }

        @Test
        void getApplicationStatus_userMismatch() {
            // Mock repository behavior
            testUser.setUserId(2L); // Simulate a different user
            when(applicationFormRepository.findById(1L)).thenReturn(Optional.of(testApplicationForm));

            // Call the method and expect exception
            IllegalStateException exception = assertThrows(IllegalStateException.class, () ->
                    applicationFormService.getApplicationStatus(1L, 1L));

            // Assertions
            assertEquals("Dieses Antragsformular ist nicht Eigentum des Nutzers", exception.getMessage());
            verify(applicationFormRepository, times(1)).findById(1L);
        }
    }


