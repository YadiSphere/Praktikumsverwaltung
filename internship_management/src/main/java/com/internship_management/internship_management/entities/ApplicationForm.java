package com.internship_management.internship_management.entities;
import com.internship_management.internship_management.enums.ApplicationStatus;
import com.internship_management.internship_management.enums.SemesterType;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Setter
@Getter
@NoArgsConstructor
@Entity
@Table
public class ApplicationForm {

    @Id
    @SequenceGenerator(
            name = "applicationForm_sequence",
            sequenceName = "applicationForm_sequence",
            allocationSize = 1
    )

    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "applicationForm_sequence"
    )

    private Long application_id;

    // Enabling the connection between this application form table and the user table in the database.
    private Long user_id;

    @OneToOne
    @JoinColumn(name = "user_id", unique = true) // unique = ensures that user can have only one application
    private User user;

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

    @Enumerated(EnumType.STRING)
    private SemesterType typeOfSemester; //Enum: SUMMER or WINTER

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
    @Transient
    private Long weeks = getWeeks();
    private String fieldOfApplication;
    private String scopeOfDuties;

    @Enumerated(EnumType.STRING)
    private ApplicationStatus applicationStatus;

    public ApplicationForm(Long user_id,
                           String firstName,
                           String lastName,
                           String matriculationNumber,
                           LocalDate birthDate,
                           String addressStudent,
                           String postalCodeAndCityStudent,
                           String phoneNumberStudent,
                           String emailStudent,
                           String supervisor,
                           Integer semester,
                           SemesterType typeOfSemester,
                           String titleOfPracticalCourses,
                           Boolean declarationOfCompletePerformanceRecords,
                           String missingPerformanceRecords,
                           Boolean applicationForExceptionalApproval,
                           String internshipCompany,
                           String addressCompany,
                           String postalCodeAndCityCompany,
                           String personOfContact,
                           String phoneNumberCompany,
                           String emailCompany,
                           LocalDate beginningOfInternshipDate,
                           LocalDate endOfInternshipDate,
                           String fieldOfApplication,
                           String scopeOfDuties) {

        this.user_id = user_id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.matriculationNumber = matriculationNumber;
        this.birthDate = birthDate;
        this.addressStudent = addressStudent;
        this.postalCodeAndCityStudent = postalCodeAndCityStudent;
        this.phoneNumberStudent = phoneNumberStudent;
        this.emailStudent = emailStudent;
        this.supervisor = supervisor;
        this.semester = semester;
        this.typeOfSemester = typeOfSemester;
        this.titleOfPracticalCourses = titleOfPracticalCourses;
        this.declarationOfCompletePerformanceRecords = declarationOfCompletePerformanceRecords;
        this.missingPerformanceRecords = missingPerformanceRecords;
        this.applicationForExceptionalApproval = applicationForExceptionalApproval;
        this.internshipCompany = internshipCompany;
        this.addressCompany = addressCompany;
        this.postalCodeAndCityCompany = postalCodeAndCityCompany;
        this.personOfContact = personOfContact;
        this.phoneNumberCompany = phoneNumberCompany;
        this.emailCompany = emailCompany;
        this.beginningOfInternshipDate = beginningOfInternshipDate;
        this.endOfInternshipDate = endOfInternshipDate;
        this.weeks = getWeeks();
        this.fieldOfApplication = fieldOfApplication;
        this.scopeOfDuties = scopeOfDuties;
    }


    public long getWeeks() {
        if (beginningOfInternshipDate != null && endOfInternshipDate != null) {
            long weeks = ChronoUnit.WEEKS.between(beginningOfInternshipDate, endOfInternshipDate);

            long daysRemainder = ChronoUnit.DAYS.between(beginningOfInternshipDate, endOfInternshipDate) % 7;
            if (daysRemainder > 0) {
                weeks++;
            }
            return weeks;
        } else {
            return 0;
        }
    }
}
