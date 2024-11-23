package com.internship_management.internship_management.Repositories;

import com.internship_management.internship_management.Entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/*
Data Access: connecting Service Layer with Database;
therefore using this interface in RegistrationService
 */
@Repository
public interface UserRepository extends JpaRepository<User, Integer> {

}

