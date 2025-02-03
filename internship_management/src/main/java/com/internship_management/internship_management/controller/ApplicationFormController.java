package com.internship_management.internship_management.controller;

import com.internship_management.internship_management.dto.ApplicationFormDTO;
import com.internship_management.internship_management.dto.ApplicationFormDTO_Lightweight;
import com.internship_management.internship_management.entities.ApplicationForm;
import com.internship_management.internship_management.enums.ApplicationStatus;
import com.internship_management.internship_management.enums.UserRole;
import com.internship_management.internship_management.repositories.ApplicationFormRepository;
import com.internship_management.internship_management.services.ApplicationFormService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.Collections;
import java.util.List;

import static org.springframework.web.servlet.support.ServletUriComponentsBuilder.fromCurrentRequest;

@RestController
@RequestMapping(path="/application-forms")
public class ApplicationFormController {

    private final ApplicationFormService applicationFormService;
    private final ApplicationFormRepository applicationFormRepository;

    @Autowired
    public ApplicationFormController(ApplicationFormService applicationFormService, ApplicationFormRepository applicationFormRepository) {
        this.applicationFormService = applicationFormService;
        this.applicationFormRepository = applicationFormRepository;
    }

    @PostMapping("/create-application/{userId}")
    public ResponseEntity<ApplicationFormDTO> createApplicationForm(@RequestBody ApplicationFormDTO applicationFormDTO, @PathVariable Long userId) {
        try {
            ApplicationFormDTO createdApplicationFormDTO = applicationFormService.saveApplicationForm(applicationFormDTO, userId);
            URI location = fromCurrentRequest()
                    .path("/{id}")
                    .buildAndExpand(createdApplicationFormDTO.getApplicationId())
                    .toUri();

            // Erfolgreiche Antwort zurückgeben
            return ResponseEntity.created(location).body(createdApplicationFormDTO);
        } catch (IllegalStateException e) {
            // Fehlerbehandlung, wenn bereits ein Antrag existiert
            return ResponseEntity.status(HttpStatus.CONFLICT).body(applicationFormDTO);
        } catch (IllegalArgumentException e) {
            // Fehlerbehandlung, wenn der Benutzer nicht gefunden wurde
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(applicationFormDTO);
        }
    }

    @PatchMapping("/delete/{applicationId}")
    public ResponseEntity<ApplicationFormDTO> deleteApplicationForm(@PathVariable Long applicationId) {
        //ApplicationFormDTO applicationFormDTO = applicationFormService.getApplicationFormByApplicationId(applicationId);
        ApplicationForm updatedApplicationForm = applicationFormRepository.findByApplicationId(applicationId);
        try {

            if (updatedApplicationForm == null) {
                ApplicationFormDTO applicationFormDTO = applicationFormService.getApplicationFormByApplicationId(applicationId);
                // Return BAD_REQUEST if the application form is not found
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(applicationFormDTO);
            }
            //Call on service to set the status to 'delete', then map the updated form to its DTO
            applicationFormService.deleteApplicationForm(updatedApplicationForm);
            ApplicationFormDTO applicationFormDTO = applicationFormService.mapEntityToDTO(updatedApplicationForm);

            //Return ResponseEntity.created(location).body(applicationFormDTO);
            return ResponseEntity.status(HttpStatus.OK).body(applicationFormDTO);
        } catch (IllegalStateException e) {
            ApplicationFormDTO applicationFormDTO = applicationFormService.getApplicationFormByApplicationId(applicationId);
            //Error handling when the application is not found
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(applicationFormDTO);
        }
    }

    @GetMapping("/details/{applicationId}")
    // assuming that the User ID is handed down from the frontend
    public ResponseEntity<ApplicationFormDTO> getMyApplicationForm(@PathVariable Long applicationId) {
        ApplicationFormDTO applicationFormDTO = applicationFormService.getApplicationFormByApplicationId(applicationId);

        //Check whether form is valid
        if (applicationFormDTO == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        // Return a response entity with HTTP status 200 (okay). Include the created applicationFormDTO in the response body.
        return ResponseEntity.status(200).body(applicationFormDTO);
    }

    //Returning all application forms.
    @GetMapping("/applications-overview")
    public ResponseEntity<List<ApplicationFormDTO_Lightweight>> getOverviewAllApplicationForms() {
        List<ApplicationFormDTO_Lightweight> applicationFormDTOS = applicationFormService.getAllApplicationForms();
        if (applicationFormDTOS.isEmpty()) {
            // Returns empty list when there aren't any application forms
            return ResponseEntity.ok(Collections.emptyList());
        }
        return ResponseEntity.ok().contentType(MediaType.APPLICATION_JSON).body(applicationFormDTOS);
    }

    //Returning a specific application's status
    @GetMapping("/status/{applicationId}")
    public ResponseEntity<ApplicationStatus> getApplicationStatus (@PathVariable Long applicationId) {
        ApplicationStatus applicationStatus = applicationFormService.getApplicationStatusByApplicationId(applicationId);
        //Check whether form is valid
        if (applicationStatus == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.status(200).body(applicationStatus);
    }

    //Overview for the student, to see their own applications
  /*  @GetMapping("/my-applications/{userId}")
    public ResponseEntity<List<ApplicationFormDTO_Lightweight>> getMyApplicationForms(@PathVariable Long userId) {
        List<ApplicationFormDTO_Lightweight> applicationFormDTOs = applicationFormService.getMyApplicationForms(userId);
        if (applicationFormDTOs.isEmpty()) {
            return ResponseEntity.ok(Collections.emptyList());
        }
        return ResponseEntity.ok().contentType(MediaType.APPLICATION_JSON).body(applicationFormDTOs);
    }
*/

    @PutMapping("/flag/{applicationId}")
    public ResponseEntity<?> flagApplicationForm(@PathVariable Long applicationId, @RequestBody ApplicationFormDTO applicationFormDTO){

        try {
            ApplicationForm applicationForm = applicationFormService.flagApplicationForm(applicationId, applicationFormDTO);
            return ResponseEntity.ok(applicationFormService.mapEntityToDTO(applicationForm));
        }
        catch (IllegalStateException  e){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    // Application is rejected by supervisor which leads to a change in the application form status.
    @PutMapping("/reject/{applicationId}")
    public ResponseEntity<?> rejectApplication(@PathVariable Long applicationId) {
        ApplicationForm applicationForm = applicationFormRepository.findByApplicationId(applicationId);
        try {
            // Call on service method
            applicationFormService.rejectApplication(applicationForm);

            if (applicationForm.getStatus() == ApplicationStatus.DECLINED){
                // Return a success status
                return ResponseEntity.status(HttpStatus.OK).body("Antrag abgelehnt.");
            } else {
                return ResponseEntity.status(400).body("Antrag konnte nicht abgelehnt werden.");
            }
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    // Saving edited application form after student adjusted it
    @PutMapping("/update/{applicationId}")
    public ResponseEntity<ApplicationFormDTO> updateFlaggedApplicationForm(
            @PathVariable Long applicationId,
            @RequestBody ApplicationFormDTO applicationFormDTO) {

        try {
            if(applicationFormExists(applicationId)){
                applicationFormService.saveEditedApplicationForm(applicationId, applicationFormDTO);

                // Return response entity
                URI location = fromCurrentRequest()
                        .path("update/{applicationId}")
                        .buildAndExpand(applicationFormDTO.getApplicationId())
                        .toUri();

                return ResponseEntity.created(location).body(applicationFormDTO);
            } else {
                // When application is not found, return 400 bad request
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(applicationFormDTO);
            }
        } catch (IllegalStateException e) {
            throw new IllegalArgumentException("Es ist ein Fehler aufgetreten");
        }
    }

    public boolean applicationFormExists(Long applicationId){
        return applicationFormRepository.findById(applicationId).isPresent();
    }

    //Accept application as the supervisor
    @PutMapping("/accept/{applicationId}")
    public ResponseEntity<?> acceptApplicationForm(@PathVariable Long applicationId) {
        ApplicationForm applicationForm = applicationFormRepository.findById(applicationId)
                .orElseThrow(() -> new IllegalStateException("Antrag mit der ID " + applicationId + " nicht gefunden."));

        try {
            if (applicationForm == null) {
                // Return BAD_REQUEST if the application form is not found
                return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
            } else {
                applicationFormService.acceptApplication(applicationForm);
            }
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(applicationForm);
        }
        return ResponseEntity.status(200).body("Antrag angenommen.");
    }
}


