package com.internship_management.internship_management.Entities;

import com.internship_management.internship_management.Enums.UserRole;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table
public class User {

    /*
    Primary Key solution for now: ID gets allocated automatically
    counting up from 1
     */

    /*
    MIT ASMA BESPRECHEN: WIE GENERIEREN WIR DIE ID'S?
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

    private long id;
    private String email;
    private String password;
    @Enumerated(EnumType.STRING)
    private UserRole userRole;

    public User(String email,
                String password) {
        /*
        Gehört das alles in diese Klasse oder in Controller?
        Wie verbinde ich diese mit den restlichen Ebenen?
        FEHLT NOCH: Fehlerausgabe, wenn User bereits vorhanden
         */

        // if Email doesn't already exist in Database, the new user will be added
        if(!emailIsUnique(email)) {
            this.email = email;
            this.password = password;

            // automatically assign roles based on email address
            if (email.contains("student.htw-berlin")) {
                this.userRole = UserRole.STUDENT;
            }
            else if (email.contains("@htw-berlin")) {
                this.userRole = UserRole.SUPERVISOR;
            }
            else {
                System.out.println("Bitte nutze deine HTW-Mailadresse.");   // enforce usage of HTW address
            }
        }
    }

    public boolean emailIsUnique(String email) {
       // return repository.existsUserByEmail(email);
        return true;
    }
}
