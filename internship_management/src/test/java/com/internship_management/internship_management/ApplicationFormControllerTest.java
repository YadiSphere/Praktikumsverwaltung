package com.internship_management.internship_management;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.internship_management.internship_management.controller.ApplicationFormController;
import com.internship_management.internship_management.dto.ApplicationFormDTO;
import com.internship_management.internship_management.entities.ApplicationForm;
import com.internship_management.internship_management.enums.ApplicationStatus;
import com.internship_management.internship_management.enums.SemesterType;
import com.internship_management.internship_management.services.ApplicationFormService;
import com.internship_management.internship_management.repositories.ApplicationFormRepository;
import com.internship_management.internship_management.repositories.UserRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;

import org.springframework.test.web.servlet.MockMvc;
import java.time.LocalDate;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ApplicationFormController.class)
public class ApplicationFormControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ApplicationFormService applicationFormService;

    @MockBean
    private ApplicationFormRepository applicationFormRepository;

    @MockBean
    private UserRepository userRepository;

    @Autowired
    private ObjectMapper objectMapper;

    // Hilfsmethode zum Erstellen eines gültigen ApplicationFormDTO
    private ApplicationFormDTO createValidApplicationFormDTO() {
        return ApplicationFormDTO.builder()
                .application_id(1L)
                .firstName("Max")
                .lastName("Mustermann")
                .matriculationNumber("123456")
                .birthDate(LocalDate.of(1990, 1, 1))
                .addressStudent("Musterstraße 1")
                .postalCodeAndCityStudent("12345 Musterstadt")
                .phoneNumberStudent("+491234567890")
                .emailStudent("max.mustermann@example.com")
                .supervisor("Dr. Supervisor")
                .semester(5)
                .typeOfSemester(SemesterType.SUMMER)
                .titleOfPracticalCourses("Praktikum")
                .declarationOfCompletePerformanceRecords(true)
                .missingPerformanceRecords("Keine")
                .applicationForExceptionalApproval(false)
                .internshipCompany("Musterfirma GmbH")
                .addressCompany("Firmenstraße 2")
                .postalCodeAndCityCompany("54321 Firmenstadt")
                .personOfContact("Herr Kontakt")
                .phoneNumberCompany("+49987654321")
                .emailCompany("kontakt@musterfirma.de")
                .beginningOfInternshipDate(LocalDate.of(2024, 1, 1))
                .endOfInternshipDate(LocalDate.of(2024, 6, 30))
                .fieldOfApplication("Softwareentwicklung")
                .scopeOfDuties("Entwicklung von Software")
                .applicationStatus(ApplicationStatus.RECEIVED)
                .build();
    }

    @Test
    public void testCreateApplicationForm_Success() throws Exception {
        // Arrange
        Long userId = 1L;

        ApplicationFormDTO applicationFormDTO = createValidApplicationFormDTO();
        ApplicationFormDTO createdApplicationFormDTO = createValidApplicationFormDTO();
        createdApplicationFormDTO.setApplication_id(2L); // Beispiel-ID für das erstellte Formular

        when(applicationFormService.saveApplicationForm(any(ApplicationFormDTO.class), eq(userId)))
                .thenReturn(createdApplicationFormDTO);

        // Act & Assert
        mockMvc.perform(post("/application-forms/{userId}", userId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(applicationFormDTO)))
                .andExpect(status().isCreated())
                .andExpect(header().exists("Location"))
                .andExpect(jsonPath("$.id").value(createdApplicationFormDTO.getApplication_id()))
                .andExpect(jsonPath("$.firstName").value("Max"))
                .andExpect(jsonPath("$.lastName").value("Mustermann"));
    }

    @Test
    public void testDeleteApplicationForm_Success() throws Exception {
        // Arrange
        Long formId = 1L;
        Long userId = 1L;

        ApplicationForm applicationForm = new ApplicationForm();
        applicationForm.setApplication_id(formId);

        ApplicationFormDTO applicationFormDTO = createValidApplicationFormDTO();
        applicationFormDTO.setApplication_id(formId);

        // Mocking der Methoden
        when(applicationFormService.getApplicationFormByUserId(userId)).thenReturn(applicationFormDTO);
        when(applicationFormRepository.findByApplicationFormId(formId)).thenReturn(applicationForm);
        when(applicationFormService.entityToDTO(applicationForm)).thenReturn(applicationFormDTO);
        Mockito.doNothing().when(applicationFormService).deleteApplicationForm(applicationForm);

        // Act & Assert
        mockMvc.perform(delete("/application-forms/{id}", formId)
                        .param("userId", userId.toString()))
                .andExpect(status().isCreated())
                .andExpect(header().exists("Location"))
                .andExpect(jsonPath("$.id").value(applicationFormDTO.getApplication_id()));
    }

    @Test
    public void testGetMyApplicationForm_Success() throws Exception {
        // Arrange
        Long userId = 1L;
        ApplicationFormDTO applicationFormDTO = createValidApplicationFormDTO();

        when(applicationFormService.getApplicationFormByUserId(userId)).thenReturn(applicationFormDTO);

        // Act & Assert
        mockMvc.perform(get("/application-forms/user/{userId}", userId))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(applicationFormDTO.getApplication_id()))
                .andExpect(jsonPath("$.firstName").value(applicationFormDTO.getFirstName()))
                .andExpect(jsonPath("$.lastName").value(applicationFormDTO.getLastName()));
    }

    @Test
    public void testTestDatabase_Success() throws Exception {
        // Arrange
        when(applicationFormRepository.count()).thenReturn(5L);

        // Act & Assert
        mockMvc.perform(get("/application-forms/test-db"))
                .andExpect(status().isOk())
                .andExpect(content().string("Database is connected successfully! Total records: 5"));
    }

    @Test
    public void testCreateApplicationForm_Conflict() throws Exception {
        // Arrange
        Long userId = 1L;

        ApplicationFormDTO applicationFormDTO = createValidApplicationFormDTO();

        // Mocken der Service-Methode, um eine IllegalStateException zu werfen
        when(applicationFormService.saveApplicationForm(any(ApplicationFormDTO.class), eq(userId)))
                .thenThrow(new IllegalStateException("Ein aktueller Antrag existiert bereits."));

        // Act & Assert
        mockMvc.perform(post("/application-forms/{userId}", userId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(applicationFormDTO)))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.firstName").value("Max"))
                .andExpect(jsonPath("$.lastName").value("Mustermann"));
    }

    @Test
    public void testCreateApplicationForm_BadRequest() throws Exception {
        // Arrange
        Long userId = 1L;

        ApplicationFormDTO applicationFormDTO = createValidApplicationFormDTO();

        // Mocken der Service-Methode, um eine IllegalArgumentException zu werfen
        when(applicationFormService.saveApplicationForm(any(ApplicationFormDTO.class), eq(userId)))
                .thenThrow(new IllegalArgumentException("Benutzer nicht gefunden"));

        // Act & Assert
        mockMvc.perform(post("/application-forms/{userId}", userId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(applicationFormDTO)))
                .andExpect(status().isBadRequest());
    }

    @Test
    public void testDeleteApplicationForm_BadRequest() throws Exception {
        // Arrange
        Long formId = 1L;
        Long userId = 1L;

        // Mocken der Service-Methode, um eine IllegalStateException zu werfen
        when(applicationFormRepository.findByApplicationFormId(formId))
                .thenReturn(null);

        // Act & Assert
        mockMvc.perform(delete("/application-forms/{id}", formId)
                        .param("userId", userId.toString()))
                .andExpect(status().isBadRequest());
    }

}
