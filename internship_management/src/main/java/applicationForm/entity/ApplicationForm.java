package applicationForm.entity;

import applicationForm.enums.SemesterType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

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

    private Long id;

    private String name;
    private String matriculationNumber;
    private LocalDate birthDate;
    private String addressStudent;
    private String postalCodeStudent;
    private String cityStudent;
    private String phoneNumberStudent;
    private String emailStudent;
    private String internshipOfficer;
    private Integer semester;

    @Enumerated(EnumType.STRING)
    private SemesterType typeOfSemester; //Enum: SUMMER or WINTER

    private String titleOfPracticalCourses;
    private Boolean declarationOfCompletePerformanceRecords;
    private String missingPerformanceRecords;
    private Boolean applicationForExceptionalApproval;
    private String internshipCompany;
    private String addressCompany;
    private String postalCodeCompany;
    private String cityCompany;
    private String internshipOfficerCompany;
    private String phoneNumberCompany;
    private String emailCompany;
    private LocalDate beginningOfInternshipDate;
    private LocalDate endOfInternshipDate;
    private Long weeks = getWeeks();
    private String fieldOfApplication;
    private String scopeOfDuties;

    public ApplicationForm(String name,
                           String matriculationNumber,
                           LocalDate birthDate,
                           String addressStudent,
                           String postalCodeStudent,
                           String cityStudent,
                           String phoneNumberStudent,
                           String emailStudent,
                           String internshipOfficer,
                           Integer semester,
                           SemesterType typeOfSemester,
                           String titleOfPracticalCourses,
                           Boolean declarationOfCompletePerformanceRecords,
                           String missingPerformanceRecords,
                           Boolean applicationForExceptionalApproval,
                           String internshipCompany,
                           String addressCompany,
                           String postalCodeCompany,
                           String cityCompany,
                           String internshipOfficerCompany,
                           String phoneNumberCompany,
                           String emailCompany,
                           LocalDate beginningOfInternshipDate,
                           LocalDate endOfInternshipDate,
                           String fieldOfApplication,
                           String scopeOfDuties) {

        this.name = name;
        this.matriculationNumber = matriculationNumber;
        this.birthDate = birthDate;
        this.addressStudent = addressStudent;
        this.postalCodeStudent = postalCodeStudent;
        this.cityStudent = cityStudent;
        this.phoneNumberStudent = phoneNumberStudent;
        this.emailStudent = emailStudent;
        this.internshipOfficer = internshipOfficer;
        this.semester = semester;
        this.typeOfSemester = typeOfSemester;
        this.titleOfPracticalCourses = titleOfPracticalCourses;
        this.declarationOfCompletePerformanceRecords = declarationOfCompletePerformanceRecords;
        this.missingPerformanceRecords = missingPerformanceRecords;
        this.applicationForExceptionalApproval = applicationForExceptionalApproval;
        this.internshipCompany = internshipCompany;
        this.addressCompany = addressCompany;
        this.postalCodeCompany = postalCodeCompany;
        this.cityCompany = cityCompany;
        this.internshipOfficerCompany = internshipOfficerCompany;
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
            // Überprüfen, ob es einen Rest gibt und ggf. aufrunden
            long daysRemainder = ChronoUnit.DAYS.between(beginningOfInternshipDate, endOfInternshipDate) % 7;
            if (daysRemainder > 0) {
                weeks++;
            }
            return weeks;
        } else {
            return 0;
        }
    }

    @Override
    public String toString() {
        return "ApplicationForm{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", matriculationNumber='" + matriculationNumber + '\'' +
                ", birthDate=" + birthDate +
                ", addressStudent='" + addressStudent + '\'' +
                ", postalCodeStudent='" + postalCodeStudent + '\'' +
                ", cityStudent='" + cityStudent + '\'' +
                ", phoneNumberStudent='" + phoneNumberStudent + '\'' +
                ", emailStudent='" + emailStudent + '\'' +
                ", internshipOfficer='" + internshipOfficer + '\'' +
                ", semester=" + semester +
                ", typeofSemester=" + typeOfSemester +
                ", titleOfPracticalCourses='" + titleOfPracticalCourses + '\'' +
                ", declarationOfCompletePerformanceRecords=" + declarationOfCompletePerformanceRecords +
                ", missingPerformanceRecords='" + missingPerformanceRecords + '\'' +
                ", applicationForExceptionalApproval=" + applicationForExceptionalApproval +
                ", apprenticeship='" + internshipCompany + '\'' +
                ", addressCompany='" + addressCompany + '\'' +
                ", postalCodeCompany='" + postalCodeCompany + '\'' +
                ", cityCompany='" + cityCompany + '\'' +
                ", internshipOfficerCompany='" + internshipOfficerCompany + '\'' +
                ", phoneNumberCompany='" + phoneNumberCompany + '\'' +
                ", emailCompany='" + emailCompany + '\'' +
                ", beginningOfInternshipDate=" + beginningOfInternshipDate +
                ", endOfInternshipDate=" + endOfInternshipDate +
                ", weeks= " + weeks +
                ", fieldOfApplication='" + fieldOfApplication + '\'' +
                ", scopeOfDuties='" + scopeOfDuties + '\'' +
                '}';
    }
}
