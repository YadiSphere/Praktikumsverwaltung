package com.internship_management.internship_management.dto;

import com.internship_management.internship_management.enums.UserRole;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.Email;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
/**
 * DTO for user data transfer.
 * <p>
 * Represents basic user details used for authentication and role management.
 * </p>
 *
 * <h2>Usage:</h2>
 * <pre>
 * UserDTO user = new UserDTO("lisa.simpson@example.com", "securePassword123");
 * </pre>
 */
public class UserDTO {

    /**
     * The unique identifier of the user.
     */
    private Long userId;

    /**
     * The user's email address (must be valid).
     */
    @Email
    private String email;

    /**
     * The user's password.
     */
    private String password;

    /**
     * The user's role (e.g.STUDENT, SUPERVISOR).
     */
    @Enumerated(EnumType.STRING)
    private UserRole userRole;

    /**
     * Constructs a new UserDTO with email and password.
     *
     * @param email    The user's email.
     * @param password The user's password.
     */
    public UserDTO(String email, String password) {
        this.email = email;
        this.password = password;
    }
}
