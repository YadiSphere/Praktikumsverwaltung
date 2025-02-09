package com.internship_management.internship_management.dto;

/*
 DTO for login response data.
  Contains details of the authenticated user and a success message.
 */
import lombok.Getter;
import lombok.Setter;

/**
 * DTO for login response.
 * <p>
 * Contains user details returned after successful authentication.
 * </p>
 *
 * <h2>Example:</h2>
 * <pre>
 * LoginResponseDTO response = new LoginResponseDTO("lisa.simpson@example.com", "STUDENT", 101L);
 * </pre>
 */
@Getter
@Setter
public class LoginResponseDTO {

    /**
     * The authenticated user's email.
     */
    private String email;

    /**
     * The user's role (e.g., STUDENT, SUPERVISOR).
     */
    private String role;

    /**
     * The user's unique ID.
     */
    private Long userId;

    /**
     * Constructs a login response DTO.
     *
     * @param email  User's email.
     * @param role   User's role.
     * @param userId User's unique ID.
     */
    public LoginResponseDTO(String email, String role, Long userId) {
        this.email = email;
        this.role = role;
        this.userId = userId;
    }
}