package com.internship_management.internship_management.entities;
import com.internship_management.internship_management.enums.ApplicationStatus;
import com.internship_management.internship_management.enums.SemesterType;
import com.internship_management.internship_management.enums.EmploymentStructure;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Entity representing an internship application.
 * <p>
 * Stores student details, internship information, and application status.
 * Mapped to the "applications" table in the database.
 * </p>
 */
@Setter
@Getter
@NoArgsConstructor
@Entity
@Table(name = "applications")
public class ApplicationForm {

    /** Unique ID of the application. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "application_id")
    private Long applicationId;

    /** The user who submitted the application. */
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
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

    /** Semester type (SUMMER or WINTER). */
    @Enumerated(EnumType.STRING)
    private SemesterType typeOfSemester;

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

    /** Number of internship weeks, calculated dynamically. */
    @Transient
    private Long weeks = getWeeks();

    /** Type of employment (e.g., FULL_TIME, PART_TIME). */
    @Enumerated
    private EmploymentStructure employmentStructure;

    private Double hrsPerWeek;
    private String fieldOfApplication;
    private String scopeOfDuties;

    /** Application status (e.g., RECEIVED, APPROVED, REJECTED). */
    @Enumerated(EnumType.STRING)
    private ApplicationStatus status;

    private String comments;

    /**
     * Creates an application form.
     */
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

    /**
     * Calculates the internship duration in weeks.
     *
     * @return The number of weeks between start and end date.
     */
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
