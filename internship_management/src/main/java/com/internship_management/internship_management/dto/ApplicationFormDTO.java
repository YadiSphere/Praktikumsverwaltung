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


/**
 * Represents the data transfer object (DTO) for managing application forms.
 * This DTO is used to encapsulate application data exchanged between layers in the application.
 *
 * <p>Each field in this class corresponds to a specific piece of information required
 * for an internship application, such as student details, internship company details,
 * and application status.</p>
 *
 * <h2>Example Usage:</h2>
 * <pre>
 * ApplicationFormDTO application = ApplicationFormDTO.builder()
 *     .applicationId(1L)
 *     .firstName("Lisa")
 *     .lastName("Simpson")
 *     .emailStudent("lisa.simpson@example.com")
 *     .internshipCompany("Tech Inc.")
 *     .build();
 * </pre>
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ApplicationFormDTO {

    /**
     * The unique identifier of the application.
     * <p><b>Example:</b> 101</p>
     */
    private Long applicationId;

    /**
     * The first name of the student applying for the internship.
     * <p><b>Example:</b> "Lisa"</p>
     */
    private String firstName;

    /**
     * The last name of the student.
     * <p><b>Example:</b> "Simpson"</p>
     */
    private String lastName;

    /**
     * The student's matriculation number provided by their institution.
     * <p><b>Example:</b> "s012345"</p>
     */
    private String matriculationNumber;

    /**
     * The date of birth of the student.
     * <p><b>Example:</b> "2000-05-15"</p>
     */
    private LocalDate birthDate;

    /**
     * The student's residential address.
     * <p><b>Example:</b> "742 Evergreen Terrace"</p>
     */
    private String addressStudent;

    /**
     * The postal code and city for the student's address.
     * <p><b>Example:</b> "12345,  Springfield"</p>
     */
    private String postalCodeAndCityStudent;

    /**
     * The student's contact phone number.
     * <p><b>Example:</b> "+49 234 567 8901"</p>
     */
    private String phoneNumberStudent;

    /**
     * The student's email address.
     * <p><b>Example:</b> "lisa.simpson@example.com"</p>
     */
    private String emailStudent;

    /**
     * The supervisor assigned to oversee the student's internship.
     * <p><b>Example:</b> "Dr. Smithers"</p>
     */
    private String supervisor;

    /**
     * The current semester of the student.
     * <p><b>Example:</b> 4</p>
     */
    private Integer semester;

    /**
     * The type of semester in which the application is being made.
     * <p><b>Possible Values:</b> SUMMER, WINTER</p>
     */
    @Enumerated
    private SemesterType typeOfSemester;

    /**
     * The title of the practical courses related to the application.
     * <p><b>Example:</b> "Software Engineering Internship"</p>
     */
    private String titleOfPracticalCourses;

    /**
     * Indicates whether the student has completed all performance records.
     * <p><b>Example:</b> true</p>
     */
    private Boolean declarationOfCompletePerformanceRecords;

    /**
     * Details of any missing performance records (if applicable).
     * <p><b>Example:</b> "Pending Mathematics Grade"</p>
     */
    private String missingPerformanceRecords;

    /**
     * Indicates if the student is applying for exceptional approval.
     * <p><b>Example:</b> false</p>
     */
    private Boolean applicationForExceptionalApproval;

    /**
     * The name of the internship company.
     * <p><b>Example:</b> "Tech Inc."</p>
     */
    private String internshipCompany;

    /**
     * The address of the internship company.
     * <p><b>Example:</b> "456 Oak Avenue"</p>
     */
    private String addressCompany;

    /**
     * The postal code and city for the internship company's address.
     * <p><b>Example:</b> "10001, New York"</p>
     */
    private String postalCodeAndCityCompany;

    /**
     * The contact person at the internship company.
     * <p><b>Example:</b> "Moe Szyslak"</p>
     */
    private String personOfContact;

    /**
     * The contact phone number for the internship company.
     * <p><b>Example:</b> "+1 345 678 9012"</p>
     */
    private String phoneNumberCompany;

    /**
     * The email address of the internship company.
     * <p><b>Example:</b> "contact@techinc.com"</p>
     */
    private String emailCompany;

    /**
     * The start date of the internship.
     * <p><b>Example:</b> "2023-06-01"</p>
     */
    private LocalDate beginningOfInternshipDate;

    /**
     * The end date of the internship.
     * <p><b>Example:</b> "2023-12-01"</p>
     */
    private LocalDate endOfInternshipDate;

    /**
     * The structure of the internship employment.
     * <p><b>Possible Values:</b> FULLTIME, PARTTIME</p>
     */
    @Enumerated
    private EmploymentStructure employmentStructure;

    /**
     * The number of hours worked per week during the internship.
     * <p><b>Example:</b> 40.0</p>
     */
    private Double hrsPerWeek;

    /**
     * The field of application during the internship.
     * <p><b>Example:</b> "Software Development"</p>
     */
    private String fieldOfApplication;

    /**
     * A brief description of the duties and responsibilities during the internship.
     * <p><b>Example:</b> "Developing backend systems and APIs."</p>
     */
    private String scopeOfDuties;

    /**
     * The current status of the application.
     * <p><b>Possible Values:</b> RECEIVED, IN_PROGRESS, ACCEPTED, DECLINED, FLAGGED, DELETED  </p>
     */
    @Enumerated
    private ApplicationStatus status;

    /**
     * Any additional comments or notes related to the application.
     * <p><b>Example:</b> "Pending HR approval."</p>
     */
    private String comments;
}
