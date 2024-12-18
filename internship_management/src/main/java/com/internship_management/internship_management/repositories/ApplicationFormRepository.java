package com.internship_management.internship_management.repositories;

import com.internship_management.internship_management.entities.ApplicationForm;
import com.internship_management.internship_management.enums.ApplicationStatus;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;



@Repository
public interface ApplicationFormRepository extends JpaRepository<ApplicationForm, Long> {

    ApplicationForm findByApplicationId(Long applicationId);

    @Transactional
    Optional<ApplicationForm> findByUserId(Long user_id);

    ApplicationForm findByUserID (Long userId);

    Optional<ApplicationForm> findAllByStatus(Enum applicationStatus);

    ApplicationStatus findStatusByApplicationId(Long applicationId);
}
