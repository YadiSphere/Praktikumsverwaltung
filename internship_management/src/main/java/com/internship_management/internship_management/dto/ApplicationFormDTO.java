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

    @NotNull(message = "Das Feld ’Vorname’ darf nicht leer sein.")
    private String firstName;

    @NotNull(message = "Das Feld ’Nachname’ darf nicht leer sein.")
    private String lastName;

    @NotNull(message ="Das Feld ’Matrikelnummer’ darf nicht leer sein.")
    @Pattern(regexp = "\\d{6}", message = "Die Matrikelnummer muss aus genau 6 Ziffern bestehen.")
    private String matriculationNumber;

    @NotNull(message = "Das Feld ’Geburtsdatum’ darf nicht leer sein.")
    private LocalDate birthDate;

    @NotNull(message = "Das Feld ’Adresse’ darf nicht leer sein.")
    private String addressStudent;

    @NotNull(message = "Das Feld ’Postleitzahl und Stadt’ darf nicht leer sein.")
    @Pattern(regexp = "\\d{5}\\s.+", message = "Das Feld muss aus einer 5-stelligen Postleitzahl und einem Stadtnamen bestehen, getrennt durch ein Leerzeichen.")
    private String postalCodeAndCityStudent;

    @NotNull(message = "Das Feld 'Telefonnumer' darf nicht leer sein.")
    @Pattern(regexp = "\\+?[0-9 ]{7,15}", message = "Die Telefonnummer enthält ungültige Zeichen.")
    private String phoneNumberStudent;

    @NotNull(message = "Das Feld ’E-Mail’ darf nicht leer sein.")
    @Email(message = "Die E-Mail-Adresse muss ein gültiges Format haben.")
    private String emailStudent;

    @NotNull(message = "Das Feld ’Praktikumsbeauftragte*r’ darf nicht leer sein.")
    private String supervisor;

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

    @NotNull(message = "Das Feld ’Postleitzahl und Stadt’ darf nicht leer sein.")
    @Pattern(regexp = "\\d{5}\\s.+", message = "Das Feld muss aus einer 5-stelligen Postleitzahl und einem Stadtnamen bestehen, getrennt durch ein Leerzeichen.")
    private String postalCodeAndCityCompany;

    @NotNull(message = "Das Feld ’Ansprechpartner*in’ darf nicht leer sein.")
    private String personOfContact;

    @NotNull(message = "Das Feld ’Telefonnummer’ darf nicht leer sein.")
    @Pattern(regexp = "\\+?[0-9 ]{7,15}", message = "Die Telefonnummer enthält ungültige Zeichen.")
    private String phoneNumberCompany;

    @Email(message = "Die E-Mail-Adresse muss ein gültiges Format haben.")
    @NotNull(message = "Das Feld ’Email-Adresse’ darf nicht leer sein.")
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
