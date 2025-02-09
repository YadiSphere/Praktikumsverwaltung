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

    /**
     * Finds an application form by its unique ID.
     *
     * @param applicationId The ID of the application.
     * @return The matching application form.
     */
    ApplicationForm findByApplicationId(Long applicationId);

    /**
     * Finds an application form by the associated user.
     *
     * @param user The user who submitted the application.
     * @return An {@link Optional} containing the application form, if found.
     */
    Optional<ApplicationForm> findByUser(User user);

    /**
     * Retrieves all applications submitted by a specific user.
     *
     * @param userId The ID of the user.
     * @return A list of application forms.
     */
    List<ApplicationForm> findByUser_UserId(Long userId);

    /**
     * Retrieves the status of an application.
     *
     * @param applicationId The ID of the application.
     * @return The current application status.
     */
    ApplicationStatus findStatusByApplicationId(Long applicationId);
}
