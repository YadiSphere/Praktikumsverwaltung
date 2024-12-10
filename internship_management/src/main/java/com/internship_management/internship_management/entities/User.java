package com.internship_management.internship_management.entities;


import com.internship_management.internship_management.enums.UserRole;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "user_accounts")
@NoArgsConstructor
public class User {

    //Primary Key solution: ID gets allocated automatically counting up from 1.
    @Id
    @SequenceGenerator(
            name = "user_Id",
            sequenceName = "user_sequence",
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "user_Id"
    )

    private Long user_id;
    private String email;
    private String password;
    @Enumerated(EnumType.STRING)
    private UserRole role;

    public User(String email, String password, UserRole role) {
        this.email = email;
        this.password = password;
        this.role = role;
    }

    // Constructor for mapping UserDTO to User in the service layer.
    public User(Long user_id, String email, String password, UserRole role) {
        this.user_id = user_id;
        this.email = email;
        this.password = password;
        this.role = role;
    }

}


