package applicationForm;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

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

    @NotNull(message = "Das Feld ’Name’ darf nicht leer sein.")
    private String name;

    @NotNull(message ="Das Feld ’Matrikelnummer’ darf nicht leer sein.")
    @Pattern(regexp = "\\d{6}", message = "Die Matrikelnummer muss aus genau 6 Ziffern bestehen.")
    private String matriculationNumber;

    @NotNull(message = "Das Feld ’Geburtsdatum’ darf nicht leer sein.")
    private LocalDate birthDate;

    @NotNull(message = "Das Feld ’Adresse’ darf nicht leer sein.")
    private String addressStudent;

    @NotNull(message = "Das Feld ’Postleitzahl’ darf nicht leer sein.")
    @Pattern(regexp = "\\d{5}", message = "Die Postleitzahl muss aus genau 5 Ziffern bestehen.")
    private String postalCodeStudent;

    @NotNull(message = "Das Feld ’Stadt’ darf nicht leer sein.")
    private String cityStudent;

    @NotNull(message = "Das Feld 'Telefonnumer' darf nicht leer sein.")
    private String phoneNumberStudent;

    @NotNull(message = "Das Feld ’E-Mail’ darf nicht leer sein.")    @Email(message = "Die E-Mail-Adresse muss ein gültiges Format haben.")
    private String emailStudent;

    @NotNull(message = "Das Feld ’Praktikumsbeauftragte*r’ darf nicht leer sein.")
    private String internshipOfficer;

    @NotNull(message = "Das Feld 'Semester' darf nicht leer sein.")
    @Min(value = 1, message = "Das Semester muss mindestens 1 sein.")
    @Max(value = 99, message = "Die Zahl darf nicht dreistellig sein.")
    private Integer semester;

    @NotNull(message = "Das Feld ’Art des Semesters' darf nicht leer sein.")
    @Enumerated(EnumType.STRING)
    private SemesterType typeOfSemester; //summer or winter

    @NotNull(message = "Das Feld ’Titel der praxisbegleitenden Lehrveranstaltungen' darf nicht leer sein.")
    private String titleOfPracticalCourses;

    @NotNull(message = "Bitte geben Sie an, ob alle Leistungsnachweise vorliegen.")
    private Boolean declarationOfCompletePerformanceRecords;

    private String missingPerformanceRecords;

    private Boolean applicationForExceptionalApproval;


    @NotNull(message = "Das Feld ’Praktikumsbetrieb’ darf nicht leer sein.")
    private String internshipCompany;

    private String company;

    @NotNull(message = "Das Feld ’Adresse’ darf nicht leer sein.")
    private String addressCompany;

    @NotNull(message = "Das Feld ’Postleitzahl’ darf nicht leer sein.")
    @Pattern(regexp = "\\d{5}", message = "Die Postleitzahl muss aus genau 5 Ziffern bestehen.")
    private String postalCodeCompany;

    @NotNull(message = "Das Feld ’Stadt’ darf nicht leer sein.")
    private String cityCompany;

    @NotNull(message = "Das Feld ’Ansprechpartner*in’ darf nicht leer sein.")
    private String internshipOfficerCompany;

    @NotNull(message = "Das Feld ’Telefonnummer’ darf nicht leer sein.")
    private String phoneNumberCompany;

    @Email(message = "Die E-Mail-Adresse muss ein gültiges Format haben.")
    @NotNull(message = "Das Feld ’Telefonnummer’ darf nicht leer sein.")
    private String emailCompany;

    @NotNull(message = "Das Feld ’Praktikumsbeginn’ darf nicht leer sein.")
    private LocalDate beginningOfInternshipDate;

    @NotNull(message = "Das Feld ’Praktikumsende’ darf nicht leer sein.")
    private LocalDate endOfInternshipDate;

    @NotNull(message = "Das Feld ’Einsatzbereich/Abteilung’ darf nicht leer sein.")
    private String fieldOfApplication;

    @NotNull(message = "Das Feld ’Tätigkeit der*des Praktikant*in’ darf nicht leer sein.")
    private String scopeOfDuties;

    public ApplicationForm() {
    }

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
                           String company,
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
        this.company = company;
        this.addressCompany = addressCompany;
        this.postalCodeCompany = postalCodeCompany;
        this.cityCompany = cityCompany;
        this.internshipOfficerCompany = internshipOfficerCompany;
        this.phoneNumberCompany = phoneNumberCompany;
        this.emailCompany = emailCompany;
        this.beginningOfInternshipDate = beginningOfInternshipDate;
        this.endOfInternshipDate = endOfInternshipDate;
        this.fieldOfApplication = fieldOfApplication;
        this.scopeOfDuties = scopeOfDuties;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMatriculationNumber() {
        return matriculationNumber;
    }

    public void setMatriculationNumber(String matriculationNumber) {
        this.matriculationNumber = matriculationNumber;
    }


    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public String getAddressStudent() {
        return addressStudent;
    }

    public void setAddressStudent(String addressStudent) {
        this.addressStudent = addressStudent;
    }

    public String getPostalCodeStudent() {
        return postalCodeStudent;
    }

    public void setPostalCodeStudent(String postalCodeStudent) {
        this.postalCodeStudent = postalCodeStudent;
    }

    public String getCityStudent() {
        return cityStudent;
    }

    public void setCityStudent(String cityStudent) {
        this.cityStudent = cityStudent;
    }

    public String getPhoneNumberStudent() {
        return phoneNumberStudent;
    }

    public void setPhoneNumberStudent(String phoneNumberStudent) {
        this.phoneNumberStudent = phoneNumberStudent;
    }

    public String getEmailStudent() {
        return emailStudent;
    }

    public void setEmailStudent(String emailStudent) {
        this.emailStudent = emailStudent;
    }

    public String getInternshipOfficer() {
        return internshipOfficer;
    }

    public void setInternshipOfficer(String internshipOfficer) {
        this.internshipOfficer = internshipOfficer;
    }

    public Integer getSemester() {
        return semester;
    }

    public void setSemester(Integer semester) {
        this.semester = semester;
    }

    public SemesterType getTypeOfSemester() {
        return typeOfSemester;
    }

    public void setTypeOfSemester(SemesterType typeofSemester) {
        this.typeOfSemester = typeofSemester;
    }

    public String getTitleOfPracticalCourses() {
        return titleOfPracticalCourses;
    }

    public void setTitleOfPracticalCourses(String titleOfPracticalCourses) {
        this.titleOfPracticalCourses = titleOfPracticalCourses;
    }

    public Boolean getDeclarationOfCompletePerformanceRecords() {
        return declarationOfCompletePerformanceRecords;
    }

    public void setDeclarationOfCompletePerformanceRecords(Boolean declarationOfCompletePerformanceRecords) {
        this.declarationOfCompletePerformanceRecords = declarationOfCompletePerformanceRecords;
    }

    public String getMissingPerformanceRecords() {
        return missingPerformanceRecords;
    }

    public void setMissingPerformanceRecords(String missingPerformanceRecords) {
        this.missingPerformanceRecords = missingPerformanceRecords;
    }

    public Boolean getApplicationForExceptionalApproval() {
        return applicationForExceptionalApproval;
    }

    public void setApplicationForExceptionalApproval(Boolean applicationForExceptionalApproval) {
        this.applicationForExceptionalApproval = applicationForExceptionalApproval;
    }

    public String getInternshipCompany() {
        return internshipCompany;
    }

    public void setInternshipCompany(String apprenticeship) {
        this.internshipCompany = apprenticeship;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getAddressCompany() {
        return addressCompany;
    }

    public void setAddressCompany(String addressCompany) {
        this.addressCompany = addressCompany;
    }

    public String getPostalCodeCompany() {
        return postalCodeCompany;
    }

    public void setPostalCodeCompany(String postalCodeCompany) {
        this.postalCodeCompany = postalCodeCompany;
    }

    public String getCityCompany() {
        return cityCompany;
    }

    public void setCityCompany(String cityCompany) {
        this.cityCompany = cityCompany;
    }

    public String getInternshipOfficerCompany() {
        return internshipOfficerCompany;
    }

    public void setInternshipOfficerCompany(String internshipOfficerCompany) {
        this.internshipOfficerCompany = internshipOfficerCompany;
    }

    public String getPhoneNumberCompany() {
        return phoneNumberCompany;
    }

    public void setPhoneNumberCompany(String phoneNumberCompany) {
        this.phoneNumberCompany = phoneNumberCompany;
    }

    public String getEmailCompany() {
        return emailCompany;
    }

    public void setEmailCompany(String emailCompany) {
        this.emailCompany = emailCompany;
    }

    public LocalDate getBeginningOfInternshipDate() {
        return beginningOfInternshipDate;
    }

    public void setBeginningOfInternshipDate(LocalDate beginningOfInternshipDate) {
        this.beginningOfInternshipDate = beginningOfInternshipDate;
    }

    public LocalDate getEndOfInternshipDate() {
        return endOfInternshipDate;
    }

    public void setEndOfInternshipDate(LocalDate endOfInternshipDate) {
        this.endOfInternshipDate = endOfInternshipDate;
    }

    public String getFieldOfApplication() {
        return fieldOfApplication;
    }

    public void setFieldOfApplication(String fieldOfApplication) {
        this.fieldOfApplication = fieldOfApplication;
    }

    public String getScopeOfDuties() {
        return scopeOfDuties;
    }

    public void setScopeOfDuties(String scopeOfDuties) {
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

    // Validierungsmethode Startdatum liegt vor Enddatum
    @AssertTrue(message = "Das Enddatum muss nach dem Startdatum liegen.")
    public boolean isEndDateAfterStartDate() {
        if (beginningOfInternshipDate != null && endOfInternshipDate != null) {
            return endOfInternshipDate.isAfter(beginningOfInternshipDate);
        } else {
            return false;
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
                ", company='" + company + '\'' +
                ", addressCompany='" + addressCompany + '\'' +
                ", postalCodeCompany='" + postalCodeCompany + '\'' +
                ", cityCompany='" + cityCompany + '\'' +
                ", internshipOfficerCompany='" + internshipOfficerCompany + '\'' +
                ", phoneNumberCompany='" + phoneNumberCompany + '\'' +
                ", emailCompany='" + emailCompany + '\'' +
                ", beginningOfInternshipDate=" + beginningOfInternshipDate +
                ", endOfInternshipDate=" + endOfInternshipDate +
                ", fieldOfApplication='" + fieldOfApplication + '\'' +
                ", scopeOfDuties='" + scopeOfDuties + '\'' +
                '}';
    }
}
