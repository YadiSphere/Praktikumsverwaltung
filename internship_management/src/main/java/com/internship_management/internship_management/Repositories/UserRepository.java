package com.internship_management.internship_management.Repositories;

import com.internship_management.internship_management.Entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/*
Data Access: connecting Service Layer with Database;
therefore using this interface in RegistrationService
 */
@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
    Optional<User> findByEmail(String email);
}