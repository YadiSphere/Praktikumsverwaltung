package com.internship_management.internship_management.repositories;

import com.internship_management.internship_management.entities.ApplicationForm;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;



@Repository
public interface ApplicationFormRepository extends JpaRepository<ApplicationForm, Long> {

    ApplicationForm findByApplicationFormId(Long applicationId);

    @Transactional
    Optional<ApplicationForm> findByUserId(Long user_id);

    Optional<ApplicationForm> findAllByApplicationStatus(Enum applicationStatus);

}
