package com.internship_management.internship_management.dto;

/*
  DTO for login request data.
 Contains the user's email and password fields.
 */
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter

public class LoginRequestDTO {


    private String email; // The user's email address
    private String password; //The user's password

    public LoginRequestDTO() {
    }

    public LoginRequestDTO(String email, String password) {
        this.email = email;
        this.password = password;
    }

    @Override
    public String toString() {
        return "LoginDTO{" +
                "email='" + email + '\'' +
                ", password='" + password + '\'' +
                '}';
    }


}
