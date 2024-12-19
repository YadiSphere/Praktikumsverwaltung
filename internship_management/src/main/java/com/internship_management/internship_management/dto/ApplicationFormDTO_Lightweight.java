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
    private Long applicationId;

    private String firstName;
    private String lastName;
    private String matriculationNumber;
    private Integer semester;
    @Enumerated
    private ApplicationStatus status;

    public ApplicationFormDTO_Lightweight(String firstName, String lastName, String matriculationNumber, Integer semester, ApplicationStatus status) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.matriculationNumber = matriculationNumber;
        this.semester = semester;
        this.status = status;
    }
}
