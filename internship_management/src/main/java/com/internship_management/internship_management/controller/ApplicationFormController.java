package com.internship_management.internship_management.controller;

import com.internship_management.internship_management.dto.ApplicationFormDTO;
import com.internship_management.internship_management.dto.ApplicationFormDTO_Lightweight;
import com.internship_management.internship_management.entities.ApplicationForm;
import com.internship_management.internship_management.enums.ApplicationStatus;
import com.internship_management.internship_management.repositories.ApplicationFormRepository;
import com.internship_management.internship_management.services.ApplicationFormService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;


/**
 * REST Controller for managing internship application forms.
 */
@RestController
@RequestMapping("/application-forms")
public class ApplicationFormController {

    private final ApplicationFormService applicationFormService;
    private final ApplicationFormRepository applicationFormRepository;

    @Autowired
    public ApplicationFormController(ApplicationFormService applicationFormService, ApplicationFormRepository applicationFormRepository) {
        this.applicationFormService = applicationFormService;
        this.applicationFormRepository = applicationFormRepository;
    }

    /**
     * Creates a new application form.
     */
    @PostMapping("/create-application/{userId}")
    public ResponseEntity<?> createApplicationForm(@RequestBody ApplicationFormDTO applicationFormDTO, @PathVariable Long userId) {
        try {
            return ResponseEntity.status(201).body(applicationFormService.saveApplicationForm(applicationFormDTO, userId));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error: " + e.getMessage());
        }
    }

    /**
     * Marks an application as deleted.
     */
    @PutMapping("/delete/{applicationId}")
    public ResponseEntity<ApplicationFormDTO> deleteApplicationForm(@PathVariable Long applicationId) {
        ApplicationForm application = applicationFormRepository.findByApplicationId(applicationId);
        if (application == null) return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);

        applicationFormService.deleteApplicationForm(application);
        return ResponseEntity.ok(applicationFormService.mapEntityToDTO(application));
    }

    /**
     * Retrieves an application by ID.
     */
    @GetMapping("/details/{applicationId}")
    public ResponseEntity<ApplicationFormDTO> getApplicationForm(@PathVariable Long applicationId) {
        ApplicationFormDTO applicationFormDTO = applicationFormService.getApplicationFormByApplicationId(applicationId);
        return applicationFormDTO != null ? ResponseEntity.ok(applicationFormDTO) : ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    /**
     * Retrieves all application forms (supervisor view).
     */
    @GetMapping("/applications-overview")
    public ResponseEntity<List<ApplicationFormDTO_Lightweight>> getAllApplicationForms() {
        List<ApplicationFormDTO_Lightweight> applications = applicationFormService.getAllApplicationForms();
        return ResponseEntity.ok(applications.isEmpty() ? Collections.emptyList() : applications);
    }

    /**
     * Gets the status of an application.
     */
    @GetMapping("/status/{applicationId}")
    public ResponseEntity<ApplicationStatus> getApplicationStatus(@PathVariable Long applicationId) {
        ApplicationStatus status = applicationFormService.getApplicationStatusByApplicationId(applicationId);
        return status != null ? ResponseEntity.ok(status) : ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    /**
     * Retrieves all applications of a specific user.
     */
    @GetMapping("/my-applications/{userId}")
    public ResponseEntity<List<ApplicationFormDTO_Lightweight>> getUserApplications(@PathVariable Long userId) {
        List<ApplicationFormDTO_Lightweight> applications = applicationFormService.getMyApplicationForms(userId);
        return ResponseEntity.ok(applications.isEmpty() ? Collections.emptyList() : applications);
    }

    /**
     * Flags an application with a comment.
     */
    @PutMapping("/flag/{applicationId}")
    public ResponseEntity<?> flagApplication(@PathVariable Long applicationId, @RequestBody String comments) {
        try {
            applicationFormService.flagApplicationForm(applicationId, comments);
            return ResponseEntity.ok(applicationFormService.getApplicationFormByApplicationId(applicationId));
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    /**
     * Rejects an application.
     */
    @PutMapping("/reject/{applicationId}")
    public ResponseEntity<?> rejectApplication(@PathVariable Long applicationId) {
        try {
            ApplicationForm applicationForm = applicationFormRepository.findByApplicationId(applicationId);
            applicationFormService.rejectApplication(applicationForm);
            return applicationForm.getStatus() == ApplicationStatus.DECLINED
                    ? ResponseEntity.ok(applicationFormService.mapEntityToDTO(applicationForm))
                    : ResponseEntity.status(400).body("Application could not be rejected.");
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    /**
     * Updates a flagged application after student edits.
     */
    @PutMapping("/update/{applicationId}")
    public ResponseEntity<ApplicationFormDTO> updateApplication(@PathVariable Long applicationId, @RequestBody ApplicationFormDTO applicationFormDTO) {
        try {
            if (applicationFormExists(applicationId)) {
                applicationFormService.saveEditedApplicationForm(applicationId, applicationFormDTO);
                return ResponseEntity.ok(applicationFormDTO);
            }
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(applicationFormDTO);
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    /**
     * Accepts an application.
     */
    @PutMapping("/accept/{applicationId}")
    public ResponseEntity<?> acceptApplication(@PathVariable Long applicationId) {
        try {
            ApplicationForm applicationForm = applicationFormRepository.findById(applicationId)
                    .orElseThrow(() -> new IllegalStateException("Application with ID " + applicationId + " not found."));
            applicationFormService.acceptApplication(applicationForm);
            return ResponseEntity.ok(applicationForm);
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    /**
     * Checks if an application form exists.
     */
    private boolean applicationFormExists(Long applicationId) {
        return applicationFormRepository.findById(applicationId).isPresent();
    }
}
