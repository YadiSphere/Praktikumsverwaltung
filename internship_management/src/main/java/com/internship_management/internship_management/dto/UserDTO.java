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
public class UserDTO {
    Long userId;

    @Email
    private String email;

    private String password;

    @Enumerated(EnumType.STRING)
    private UserRole userRole;

    public UserDTO(String email, String password){
        this.email = email;
        this.password = password;
    }

}

