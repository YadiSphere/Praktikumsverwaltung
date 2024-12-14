package com.internship_management.internship_management.dto;

import com.internship_management.internship_management.enums.UserRole;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class UserDTO {
    Long user_id;

    @Email
    private String email;

    private String password;

    @Enumerated(EnumType.STRING)
    private UserRole userRole;

    public UserDTO(String email, String password){
        this.email = email;
        this.password = password;
        this.userRole = determineUserRole(this.email);
    }

    public UserRole determineUserRole(String email) throws IllegalArgumentException {
        /* Roles are automatically assigned based on email address. The system automatically does this to avoid users assigning themselves incorrectly.
        If the email address has the HTW's student email format, the role STUDENT is assigned; otherwise, they become a SUPERVISOR.*/
        if (email.contains("student.htw-berlin")) {
            return UserRole.STUDENT;
        }
        else if (email.contains("@htw-berlin")) {
            return UserRole.SUPERVISOR;
        }
        else {
            // Usage of HTW address is enforced, because without one the roles can't be automatically assigned.
            throw new IllegalArgumentException("Bitte gib eine gültige HTW-Mailadresse an.");
        }
    }
}

