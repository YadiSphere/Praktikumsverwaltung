package com.internship_management.internship_management.dto;

import com.internship_management.internship_management.enums.ApplicationStatus;
import com.internship_management.internship_management.enums.SemesterType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.*;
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

    private Long application_id;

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
    private String fieldOfApplication;
    private String scopeOfDuties;

    @Enumerated
    private ApplicationStatus status;

}
