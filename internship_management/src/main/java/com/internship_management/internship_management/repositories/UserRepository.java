package com.internship_management.internship_management.repositories;


import com.internship_management.internship_management.entities.User;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

// This interface represents the data access layer of the user management. It connects the service layer with the database, enabling the storing of new users there.

/**
 * Repository for managing users in the database.
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    /**
     * Finds a user by email.
     *
     * @param email The email address.
     * @return An {@link Optional} containing the user if found.
     */
    Optional<User> findByEmail(String email);

    /**
     * Finds a user by ID.
     *
     * @param userId The user's ID.
     * @return An {@link Optional} containing the user if found.
     */
    Optional<User> findById(Long userId);
}