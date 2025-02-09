package com.internship_management.internship_management.entities;


import com.internship_management.internship_management.enums.UserRole;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Entity representing a user in the system.
 * <p>
 * Stores user authentication details and role.
 * Mapped to the "users" table in the database.
 * </p>
 */
@Entity
@Getter
@Setter
@Table(name = "users")
@NoArgsConstructor
public class User {

    /** Unique ID of the user (auto-incremented). */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Long userId;

    /** User's email address. */
    private String email;

    /** User's password. */
    private String password;

    /** User role (e.g., STUDENT, SUPERVISOR). */
    @Enumerated(EnumType.STRING)
    private UserRole role;

    /**
     * Creates a new user.
     *
     * @param email    The user's email address.
     * @param password The user's password.
     * @param role     The user's assigned role.
     */
    public User(String email, String password, UserRole role) {
        this.email = email;
        this.password = password;
        this.role = role;
    }
}
