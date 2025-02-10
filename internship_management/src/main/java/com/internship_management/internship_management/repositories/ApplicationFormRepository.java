package com.internship_management.internship_management.repositories;

import com.internship_management.internship_management.entities.ApplicationForm;
import com.internship_management.internship_management.entities.User;
import com.internship_management.internship_management.enums.ApplicationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for managing application forms.
 * <p>
 * Provides database access methods for handling internship applications.
 * Extends {@link JpaRepository} to support basic CRUD operations.
 * </p>
 */
@Repository
public interface ApplicationFormRepository extends JpaRepository<ApplicationForm, Long> {

    ApplicationForm findByApplicationId(Long applicationId);

    Optional<ApplicationForm>findByUser(User user);

    List<ApplicationForm> findByUser_UserId(Long userId);

    ApplicationStatus findStatusByApplicationId(Long applicationId);
}

