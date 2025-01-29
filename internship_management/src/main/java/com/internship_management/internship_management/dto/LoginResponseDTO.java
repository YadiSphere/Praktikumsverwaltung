package com.internship_management.internship_management.dto;

/*
 DTO for login response data.
  Contains details of the authenticated user and a success message.
 */
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginResponseDTO {

    private String email; // The email of the authenticated user
    private String role; // The role of the user (e.g., STUDENT, SUPERVISOR)
    private String message; // A message indicating successful login
    private Long userId;

    public LoginResponseDTO(String email, String role, Long userId) {
        this.email = email;
        this.role = role;
        this.message = message;
        this.userId = userId;
    }
}