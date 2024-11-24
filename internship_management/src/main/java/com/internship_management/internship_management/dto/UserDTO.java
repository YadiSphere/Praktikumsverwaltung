package com.internship_management.internship_management.dto;

import com.internship_management.internship_management.Enums.UserRole;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserDTO {
    @NotBlank
    @Email
    private String email;

    @NotBlank
    private String password;

    @Enumerated(EnumType.STRING)
    private UserRole userRole;

    public UserDTO(String email, String password, UserRole userRole) {
        this.email = email;
        this.password = password;
        this.userRole = determineUserRole(this.email);
    }

    public UserRole determineUserRole(String email) {
        // Roles are automatically assigned based on email address. The system automatically does this to avoid users assigning themselves incorrectly.
        // If email address has the HTW's student email format, the role student is assigned; otherwise, they become a supervisor.
        if (email.contains("student.htw-berlin")) {
            return UserRole.STUDENT;
        }
        else if (email.contains("@htw-berlin")) {
            return UserRole.SUPERVISOR;
        }
        else {
            // Usage of HTW address is enforced, because otherwise the roles can't be automatically assigned.
            throw new IllegalArgumentException("Bitte gib eine gültige HTW-Mailadresse an.");

            // BRAUCHE ICH hier eine HTTP Aktion
        }
    }
}
