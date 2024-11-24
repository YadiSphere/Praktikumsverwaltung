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
@NoArgsConstructor
@Table
public class User {

    /*
    Primary Key solution for now: ID gets allocated automatically
    counting up from 1
     */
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

    public User(String email, String password) {
        // FEHLT NOCH: Fehlerausgabe, wenn User bereits vorhanden

        // WIE STELLE ich sicher, dass die richtigen contructors genutzt werden?

        // If email address doesn't already exist in database, the new user will be assumed to be unregistered
        // until now and is added
        if(!userAlreadyExists(email)) {
            this.email = email;
            this.password = password;
            this.userRole = determineUserRole(this.email);
        }
        /*
        else
            return exception "User existiert bereits."
         */

    }

    // Constructor for mapping UserDTO to User in the service layer
    public User(long id, String email, String password, UserRole userRole) {
        this.id = id;
        this.email = email;
        this.password = password;
        this.userRole = userRole;
    }

    // Check, whether the user already exists in the database by checking for duplicate
    // email addresses before saving new user to the database
    public boolean userAlreadyExists(String email) {
        // MIT KORREKTEN Werten/Bezeichnungen passend zur DB anpassen
        // --> Members, email
        // CODE ROT, weil noch keine Verbindung zur DB
        PreparedStatement st = connection.prepareStatement("select * from Members where email = ?");
        st.setString(1, email);
        ResultSet r1=st.executeQuery();
        if(r1.next()) {
            boolean userExists = true;
        }
        return false;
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
            System.out.println("Bitte nutze deine HTW-Mailadresse.");
            // WAS MUSS HIER HIN? (EXCEPTION?)
            return null;
        }
    }
}
