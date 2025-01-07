package com.internship_management.internship_management;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.internship_management.internship_management.controller.ApplicationFormController;
import com.internship_management.internship_management.dto.ApplicationFormDTO;
import com.internship_management.internship_management.dto.ApplicationFormDTO_Lightweight;
import com.internship_management.internship_management.enums.ApplicationStatus;
import com.internship_management.internship_management.enums.EmploymentStructure;
import com.internship_management.internship_management.enums.SemesterType;
import com.internship_management.internship_management.services.ApplicationFormService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.http.MediaType.APPLICATION_JSON;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;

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

    private ApplicationFormDTO createValidApplicationFormDTO() {
        return ApplicationFormDTO.builder()
                .firstName("Max")
                .lastName("Mustermann")
                .matriculationNumber("123456")
                .birthDate(LocalDate.parse("1990-01-01"))
                .addressStudent("Musterstraße 1")
                .postalCodeAndCityStudent("12345 Musterstadt")
                .phoneNumberStudent("+491234567890")
                .emailStudent("max.mustermann@student.htw-berlin.de")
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
    private ApplicationFormDTO createInvalidApplicationFormDTO(){
        return ApplicationFormDTO.builder()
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
                .beginningOfInternshipDate(LocalDate.of(2025, 04, 30))
                .endOfInternshipDate(LocalDate.of(2025, 05, 02))
                .employmentStructure(EmploymentStructure.PARTTIME)
                .hrsPerWeek(12.5)
                .fieldOfApplication("IT")
                .scopeOfDuties("tasks")
                .status(ApplicationStatus.DECLINED)
                .build();
    }
    private ApplicationFormDTO_Lightweight createValidApplicationFormDTO_Lightweight() {
        return ApplicationFormDTO_Lightweight.builder()
                .firstName("Max")
                .lastName("Mustermann")
                .matriculationNumber("123456")
                .semester(5)
                .status(ApplicationStatus.RECEIVED)
                .build();
    }
    private ApplicationFormDTO_Lightweight createValidApplicationFormDTO_Lightweight2() {
        return ApplicationFormDTO_Lightweight.builder()
                .firstName("Lisa")
                .lastName("Musterfrau")
                .matriculationNumber("9876543")
                .semester(3)
                .status(ApplicationStatus.RECEIVED)
                .build();
    }

    @Test
    public void testCreateApplicationForm_Success() throws Exception {
        // Arrange
        Long userId = 3L;
        ApplicationFormDTO applicationFormDTO = createValidApplicationFormDTO();
        ApplicationFormDTO createdApplicationFormDTO = createValidApplicationFormDTO();
        createdApplicationFormDTO.setApplicationId(2L); // Beispiel-ID für das erstellte Formular

        when(applicationFormService.saveApplicationForm(any(ApplicationFormDTO.class), eq(userId)))
                .thenReturn(createdApplicationFormDTO);

        // Act & Assert
        mockMvc.perform(post("/application-forms/{userId}", userId)
                        .contentType(APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(applicationFormDTO)))
                .andExpect(status().isOk())
                .andExpect(header().exists("Location"))
                .andExpect(jsonPath("$.applicationId").value(createdApplicationFormDTO.getApplicationId()))
                .andExpect(jsonPath("$.firstName").value("Max"))
                .andExpect(jsonPath("$.lastName").value("Mustermann"));
    }

    @Test
    public void getOverviewAllApplicationForms() throws Exception {
        // Create forms to display
        ApplicationFormDTO_Lightweight form1 = createValidApplicationFormDTO_Lightweight();
        ApplicationFormDTO_Lightweight form2 = createValidApplicationFormDTO_Lightweight2();

        List<ApplicationFormDTO_Lightweight> mockForms = Arrays.asList(form1, form2);
        when(applicationFormService.getOverviewOfAllApplicationForms()).thenReturn(mockForms);

        // Act & assert
        mockMvc.perform(get("/application-forms/applications-overview")
                        .contentType(APPLICATION_JSON))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].applicationId").value(1L))
                .andExpect(jsonPath("$[0].firstName").value("John"))
                .andExpect(jsonPath("$[0].lastName").value("Doe"))
                .andExpect(jsonPath("$[0].status").value("RECEIVED"))
                .andExpect(jsonPath("$[1].applicationId").value(2L))
                .andExpect(jsonPath("$[1].firstName").value("Jane"))
                .andExpect(jsonPath("$[1].lastName").value("Doe"))
                .andExpect(jsonPath("$[1].status").value("DECLINED"));
    }

    @Test
    public void acceptApplicationForm() {
        ApplicationFormDTO applicationFormDTO = createValidApplicationFormDTO();
        applicationFormController.acceptApplication(2L, applicationFormDTO);
        assertEquals(ApplicationStatus.ACCEPTED, applicationFormDTO.getStatus());
    }

    @Test
    public void rejectApplicationForm() {
        ApplicationFormDTO applicationFormDTO = createValidApplicationFormDTO();
        applicationFormController.rejectApplication(3L, applicationFormDTO);
        assertEquals(ApplicationStatus.DECLINED, applicationFormDTO.getStatus());
    }

    @Test
    public void allWorkingDaysInternship() {
        ApplicationFormDTO applicationFormDTO = createInvalidApplicationFormDTO();
        double result = applicationFormService.allWorkingDaysInternship(applicationFormDTO);
        assertEquals(1, result);
    }

    @Test
    public void requiredWorkingHrsFulfilled_Success() {
        ApplicationFormDTO applicationFormDTO = createValidApplicationFormDTO();
        assertEquals(true, applicationFormService.requiredWorkingHrsFulfilled(applicationFormDTO));
    }

    @Test
    public void requiredWorkingHrsFulfilled_Failure() {
        ApplicationFormDTO applicationFormDTO = createInvalidApplicationFormDTO();
        assertEquals(false, applicationFormService.requiredWorkingHrsFulfilled(applicationFormDTO));
    }
}