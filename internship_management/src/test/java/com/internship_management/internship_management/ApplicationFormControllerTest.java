package com.internship_management.internship_management;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.internship_management.internship_management.controller.ApplicationFormController;
import com.internship_management.internship_management.dto.ApplicationFormDTO;
import com.internship_management.internship_management.enums.ApplicationStatus;
import com.internship_management.internship_management.enums.SemesterType;
import com.internship_management.internship_management.enums.WorkMode;
import com.internship_management.internship_management.services.ApplicationFormService;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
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

    @MockBean
    private ApplicationFormController applicationFormController;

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

    @Test
    public void getOverviewAllApplicationForms() throws Exception {
        // Create forms to display
        ApplicationFormDTO form1 = ApplicationFormDTO.builder()
                .applicationId(1L)
                .firstName("John")
                .lastName("Doe")
                .matriculationNumber("123")
                .birthDate(LocalDate.of(2001, 01, 01))
                .addressStudent("Street")
                .postalCodeAndCityStudent("1234 City")
                .phoneNumberStudent("1234567890")
                .emailStudent("john@student.htw-berlin.de")
                .supervisor("Mr. Supervisor")
                .semester(3)
                .typeOfSemester(SemesterType.SUMMER)
                .titleOfPracticalCourses("Software Engineering")
                .declarationOfCompletePerformanceRecords(true)
                .missingPerformanceRecords(null)
                .applicationForExceptionalApproval(false)
                .internshipCompany("TechCorp")
                .addressCompany("Street")
                .postalCodeAndCityCompany("1234 City")
                .personOfContact("Mrs Teamlead")
                .phoneNumberCompany("0122345")
                .emailCompany("teamlead@mail.com")
                .beginningOfInternshipDate(LocalDate.of(2025, 03, 01))
                .endOfInternshipDate(LocalDate.of(2025, 07, 30))
                .workMode(WorkMode.FULLTIME)
                .hrsPerWeek(12.5)
                .fieldOfApplication("IT")
                .scopeOfDuties("tasks")
                .status(ApplicationStatus.RECEIVED)
                .build();

        ApplicationFormDTO form2 = ApplicationFormDTO.builder()
                .applicationId(2L)
                .firstName("Jane")
                .lastName("Doe")
                .matriculationNumber("123")
                .birthDate(LocalDate.of(2000, 11, 11))
                .addressStudent("Street")
                .postalCodeAndCityStudent("1234 City")
                .phoneNumberStudent("1234567890")
                .emailStudent("jane@student.htw-berlin.de")
                .supervisor("Mrs Supervisor")
                .semester(5)
                .typeOfSemester(SemesterType.WINTER)
                .titleOfPracticalCourses("Data Analytics")
                .declarationOfCompletePerformanceRecords(true)
                .missingPerformanceRecords(null)
                .applicationForExceptionalApproval(false)
                .internshipCompany("TechCorp")
                .addressCompany("Street")
                .postalCodeAndCityCompany("1234 City")
                .personOfContact("Mr Teamlead")
                .phoneNumberCompany("0122345")
                .emailCompany("teamlead-2@mail.com")
                .beginningOfInternshipDate(LocalDate.of(2025, 03, 01))
                .endOfInternshipDate(LocalDate.of(2025, 07, 30))
                .workMode(WorkMode.PARTTIME)
                .hrsPerWeek(12.5)
                .fieldOfApplication("IT")
                .scopeOfDuties("tasks")
                .status(ApplicationStatus.DECLINED)
                .build();

        List<ApplicationFormDTO> mockForms = Arrays.asList(form1, form2);
        when(applicationFormService.getAllApplicationForms()).thenReturn(mockForms);

        // Act & assert
        mockMvc.perform(get("/application-forms/applications-overview")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
//                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$[0].applicationId").value(1L))
                .andExpect(jsonPath("$[0].firstName").value("John"))
                .andExpect(jsonPath("$[0].lastName").value("Doe"))
                .andExpect(jsonPath("$[0].status").value("RECEIVED"))
                .andExpect(jsonPath("$[1].applicationId").value(2L))
                .andExpect(jsonPath("$[1].firstName").value("Jane"))
                .andExpect(jsonPath("$[1].lastName").value("Doe"))
                .andExpect(jsonPath("$[1].status").value("DECLINED"));
    }
}
