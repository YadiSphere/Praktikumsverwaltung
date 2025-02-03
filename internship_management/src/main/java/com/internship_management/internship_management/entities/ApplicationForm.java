package com.internship_management.internship_management.entities;
import com.internship_management.internship_management.enums.ApplicationStatus;
import com.internship_management.internship_management.enums.SemesterType;
import com.internship_management.internship_management.enums.EmploymentStructure;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Setter
@Getter
@NoArgsConstructor
@Entity
@Table(name = "internship_application")
public class ApplicationForm {

    @Id
    @SequenceGenerator(
            name = "application_id",
            sequenceName = "application_sequence",
            allocationSize = 1
    )

    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "application_sequence"
    )

    private Long applicationId;

    @OneToOne
    @JoinColumn(name = "user_id", unique = true)
    private User user;

    /*Commented out because these changes made a new column user.user_id appear in the
    database when submitting an application.
     */
    /*@ManyToOne //because a user is allowed to have multiple applications
    private User user;

    @JoinColumn(name = "user_id") //telling Spring which column it should look for when given a user's ID
    private Long userId;*/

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
    @Enumerated
    private EmploymentStructure employmentStructure;
    private Double hrsPerWeek;
    private String fieldOfApplication;
    private String scopeOfDuties;

    @Enumerated(EnumType.STRING)
    private ApplicationStatus status;

    private String comments;

    public ApplicationForm(String firstName,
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
                           EmploymentStructure employmentStructure,
                           Double hrsPerWeek,
                           String fieldOfApplication,
                           String scopeOfDuties) {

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
        this.employmentStructure = employmentStructure;
        this.hrsPerWeek = hrsPerWeek;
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
