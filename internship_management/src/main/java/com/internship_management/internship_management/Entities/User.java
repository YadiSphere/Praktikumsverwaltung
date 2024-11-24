package com.internship_management.internship_management.Entities;

import com.internship_management.internship_management.Enums.UserRole;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.PreparedStatement;
import java.sql.ResultSet;

@Entity
@Getter
@Setter
@Table
@NoArgsConstructor
public class User {

    //Primary Key solution: ID gets allocated automatically counting up from 1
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

    /*
    MIT MERCAN BESPRECHEN: WIE BENENNEN WIR DIESE FELDER (EINHEITLICH)?
    damit sie im PostMapping (Controller dann korrekt erkannt werden)
    */
    private long id;
    private String email;
    private String password;
    @Enumerated(EnumType.STRING)
    private UserRole userRole;

    public User(String email, String password, UserRole userRole) {
        this.email = email;
        this.password = password;
        this.userRole = userRole;
    }

    // Constructor for mapping UserDTO to User in the service layer
    public User(long id, String email, String password, UserRole userRole) {
        this.id = id;
        this.email = email;
        this.password = password;
        this.userRole = userRole;
    }
}
