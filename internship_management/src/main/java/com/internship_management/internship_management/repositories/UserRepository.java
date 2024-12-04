package com.internship_management.internship_management.repositories;


import com.internship_management.internship_management.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

// This interface represents the data access layer of the user management. It connects the service layer with the database, enabling the storing of new users there.

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // This operation enables the search for a specific email in the database to prevent the storage of an already existing user (see UserController class).
    Optional<User> findByEmail(String email);

    Optional<User> findById(Integer userId);

    boolean userAlreadyExistsByEmail(String email);
}

