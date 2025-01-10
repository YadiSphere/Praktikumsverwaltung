package com.internship_management.internship_management.dto;

import com.internship_management.internship_management.enums.ApplicationStatus;
import com.internship_management.internship_management.enums.SemesterType;
import com.internship_management.internship_management.enums.EmploymentStructure;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;


@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ApplicationFormDTO {

    private Long applicationId;

    private String firstName;
    private String lastName;
    private String matriculationNumber;
    private LocalDate birthDate;
    private String addressStudent;
    private String postalCodeAndCityStudent;
    private String phoneNumberStudent;
    private String emailStudent;
    private String supervisor;
    private Integer semester;
    @Enumerated
    private SemesterType typeOfSemester; // Enum: SUMMER or WINTER
    private String titleOfPracticalCourses;
    private Boolean declarationOfCompletePerformanceRecords;
    private String missingPerformanceRecords;
    private Boolean applicationForExceptionalApproval;
    private String internshipCompany;
    private String addressCompany;
    private String postalCodeAndCityCompany;
    private String personOfContact;
    private String phoneNumberCompany;
    private String emailCompany;
    private LocalDate beginningOfInternshipDate;
    private LocalDate endOfInternshipDate;
    @Enumerated
    private EmploymentStructure employmentStructure;
    private Double hrsPerWeek;
    private String fieldOfApplication;
    private String scopeOfDuties;

    @Enumerated
    private ApplicationStatus status;

    private String comments;

    public ApplicationFormDTO(String firstName, String lastName, String matriculationNumber, Integer semester, ApplicationStatus status) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.matriculationNumber = matriculationNumber;
        this.semester = semester;
        this.status = status;
    }
}
