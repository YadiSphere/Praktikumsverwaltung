package com.internship_management.internship_management.dto;

import com.internship_management.internship_management.enums.ApplicationStatus;
import jakarta.persistence.Enumerated;
import lombok.*;


@Data
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApplicationFormDTO_Lightweight {

    /**
     * The unique identifier of the application.
     */
    private Long applicationId;

    /**
     * The student's full name (first + last name).
     */
    private String name;

    /**
     * The student's university-assigned matriculation number.
     */
    private String matriculationNumber;

    /**
     * The student's current semester.
     */
    private Integer semester;

    /**
     * The application's current status (e.g.RECEIVED, IN_PROGRESS, ACCEPTED, DECLINED, FLAGGED, DELETED).
     */
    @Enumerated
    private ApplicationStatus status;

    /**
     * Constructs a lightweight application DTO.
     *
     * @param applicationId      Application ID.
     * @param firstName          Student's first name.
     * @param lastName           Student's last name.
     * @param matriculationNumber Student's matriculation number.
     * @param semester           Student's current semester.
     * @param status             Application status.
     */
    public ApplicationFormDTO_Lightweight(Long applicationId, String firstName, String lastName, String matriculationNumber, Integer semester, ApplicationStatus status) {
        this.applicationId = applicationId;
        this.name = firstName + " " + lastName;
        this.matriculationNumber = matriculationNumber;
        this.semester = semester;
        this.status = status;
    }
}