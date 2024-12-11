package com.internship_management.internship_management;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.internship_management.internship_management.controller.ApplicationFormController;
import com.internship_management.internship_management.dto.ApplicationFormDTO;
import com.internship_management.internship_management.enums.SemesterType;
import com.internship_management.internship_management.services.ApplicationFormService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ApplicationFormController.class)
public class ApplicationFormControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private ApplicationFormService applicationFormService;

    @Test
    public void testCreateApplicationForm_Success() throws Exception {
        // Arrange
        Long userId = 1L;

        ApplicationFormDTO applicationFormDTO = createValidApplicationFormDTO();
        ApplicationFormDTO createdApplicationFormDTO = createValidApplicationFormDTO();
        createdApplicationFormDTO.setApplicationId(2L); // Beispiel-ID für das erstellte Formular

        when(applicationFormService.saveApplicationForm(any(ApplicationFormDTO.class), eq(userId)))
                .thenReturn(createdApplicationFormDTO);

        // Act & Assert
        mockMvc.perform(post("/application-forms/{userId}", userId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(applicationFormDTO)))
                .andExpect(status().isCreated())
                .andExpect(header().exists("Location"))
                .andExpect(jsonPath("$.applicationId").value(createdApplicationFormDTO.getApplicationId()))
                .andExpect(jsonPath("$.firstName").value("Max"))
                .andExpect(jsonPath("$.lastName").value("Mustermann"));
    }

    private ApplicationFormDTO createValidApplicationFormDTO() {
        return ApplicationFormDTO.builder()
                .firstName("Max")
                .lastName("Mustermann")
                .matriculationNumber("123456")
                .birthDate(LocalDate.parse("1990-01-01"))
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
                .beginningOfInternshipDate(LocalDate.parse("2024-01-01"))
                .endOfInternshipDate(LocalDate.parse("2024-06-30"))
                .fieldOfApplication("Softwareentwicklung")
                .scopeOfDuties("Entwicklung von Software")
                .build();
    }
}
