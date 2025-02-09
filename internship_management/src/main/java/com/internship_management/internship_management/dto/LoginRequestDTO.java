package com.internship_management.internship_management.dto;

/*
  DTO for login request data.
 Contains the user's email and password fields.
 */
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter

/**
 * DTO for user login requests.
 * <p>
 * Captures user credentials (email & password) and transmits them from
 * the frontend to the backend for authentication.
 * </p>
 *
 * <h2>Usage:</h2>
 * <pre>
 * LoginRequestDTO login = new LoginRequestDTO("lisa.simpson@example.com", "snowbell123");
 * </pre>
 */
public class LoginRequestDTO {

    /**
     * The email address of the user attempting to log in.
     * <p><b>Example:</b> "lisa.simpson@example.com"</p>
     */
    private String email;

    /**
     * The password of the user attempting to log in.
     * <p><b>Example:</b> "snowbell123"</p>
     */
    private String password;

    /**
     * Default no-argument constructor.
     * <p>Creates an empty instance of {@code LoginRequestDTO}.</p>
     */
    public LoginRequestDTO() {
    }

    /**
     * Constructs a new login request DTO with the provided email and password.
     *
     * @param email    The user's email address.
     * @param password The user's password.
     */
    public LoginRequestDTO(String email, String password) {
        this.email = email;
        this.password = password;
    }


    @Override
    public String toString() {
        return "LoginRequestDTO{" +
                "email='" + email + '\'' +
                ", password='" + password + '\'' +
                '}';
    }
}