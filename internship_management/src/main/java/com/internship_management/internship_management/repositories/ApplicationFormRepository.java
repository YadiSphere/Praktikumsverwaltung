package com.internship_management.internship_management.repositories;

import com.internship_management.internship_management.entities.ApplicationForm;
import com.internship_management.internship_management.enums.ApplicationStatus;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;



@Repository
public interface ApplicationFormRepository extends JpaRepository<ApplicationForm, Long> {

    ApplicationForm findByApplicationId(Long applicationId);

    @Transactional
    Optional<ApplicationForm> findByUser_UserId(Long user_id);

    //List<ApplicationForm> findByUserId(Long user_id);

    ApplicationStatus findStatusByApplicationId(Long applicationId);
}
