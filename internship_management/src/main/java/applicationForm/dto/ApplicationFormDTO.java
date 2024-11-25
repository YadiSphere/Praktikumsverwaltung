package applicationForm.dto;

import applicationForm.enums.ApplicationStatus;
import applicationForm.enums.SemesterType;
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
    @Pattern(regexp = "\\+?[0-9 ]{7,15}", message = "Die Telefonnummer enthält ungültige Zeichen.")
    private String phoneNumberStudent;

    @NotNull(message = "Das Feld ’E-Mail’ darf nicht leer sein.")
    @Email(message = "Die E-Mail-Adresse muss ein gültiges Format haben.")
    private String emailStudent;

    @NotNull(message = "Das Feld ’Praktikumsbeauftragte*r’ darf nicht leer sein.")
    private String internshipOfficer;

    @NotNull(message = "Das Feld 'Semester' darf nicht leer sein.")
    @Min(value = 1, message = "Das Semester muss mindestens 1 sein.")
    @Max(value = 99, message = "Die Zahl darf nicht dreistellig sein.")
    private Integer semester;

    @NotNull(message = "Das Feld ’Art des Semesters' darf nicht leer sein.")
    private SemesterType typeOfSemester; // Enum: SUMMER or WINTER

    @NotNull(message = "Das Feld ’Titel der praxisbegleitenden Lehrveranstaltungen' darf nicht leer sein.")
    private String titleOfPracticalCourses;

    @NotNull(message = "Das Feld 'Erklärung aller Leistungsnachweise' darf nicht leer sein.")
    private Boolean declarationOfCompletePerformanceRecords;

    @NotNull(message = "Das Feld 'Fehlende Leistungsnachweise darf nicht leer sein.")
    private String missingPerformanceRecords;

    @NotNull(message = "Bitte geben Sie an, ob ein Antrag auf Ausnahmegenehmigung gestellt wird.")
    private Boolean applicationForExceptionalApproval;

    @NotNull(message = "Das Feld ’Praktikumsbetrieb’ darf nicht leer sein.")
    private String internshipCompany;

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
    @Pattern(regexp = "\\+?[0-9 ]{7,15}", message = "Die Telefonnummer enthält ungültige Zeichen.")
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

    @Enumerated
    private ApplicationStatus applicationStatus;


}
