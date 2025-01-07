package com.internship_management.internship_management.controller;

import com.internship_management.internship_management.dto.ApplicationFormDTO;
import com.internship_management.internship_management.dto.ApplicationFormDTO_Lightweight;
import com.internship_management.internship_management.entities.ApplicationForm;
import com.internship_management.internship_management.enums.ApplicationStatus;
import com.internship_management.internship_management.repositories.ApplicationFormRepository;
import com.internship_management.internship_management.repositories.UserRepository;
import com.internship_management.internship_management.services.ApplicationFormService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping(path="/application-forms")
public class ApplicationFormController {

    private final ApplicationFormService applicationFormService;
    private final ApplicationFormRepository applicationFormRepository;

    @Autowired
    public ApplicationFormController(ApplicationFormService applicationFormService, ApplicationFormRepository applicationFormRepository, UserRepository userRepository) {
        this.applicationFormService = applicationFormService;
        this.applicationFormRepository = applicationFormRepository;
    }

    @PostMapping("/{userId}")
    public ResponseEntity<ApplicationFormDTO> createApplicationForm(@RequestBody ApplicationFormDTO applicationFormDTO, @PathVariable Long userId) {
       try {
            ApplicationFormDTO createdApplicationFormDTO = applicationFormService.saveApplicationForm(applicationFormDTO, userId);
            URI location = ServletUriComponentsBuilder
                   .fromCurrentRequest()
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

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteApplicationForm(@PathVariable Long id, @RequestParam Long userId) {
        try {
            // Prüfen, ob der Antrag existiert
            ApplicationForm applicationForm = applicationFormRepository.findByApplicationId(id);
            if (applicationForm == null) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body("Antrag mit der ID " + id + " wurde nicht gefunden.");
            }

            // Überprüfen, ob der Status IN_PROGRESS oder ACCEPTED ist
            if (applicationForm.getStatus() == ApplicationStatus.IN_PROGRESS
                    || applicationForm.getStatus() == ApplicationStatus.ACCEPTED) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN)
                        .body("Löschen nicht möglich. Der Antrag hat den Status: "
                                + applicationForm.getStatus());
            }

            // Antragstatus auf gelöscht, wenn die Bedingungen erfüllt sind
            applicationFormService.deleteApplicationForm(applicationForm);

            return ResponseEntity.status(HttpStatus.OK)
                    .body("Antrag mit der ID " + id + " wurde erfolgreich gelöscht.");

        } catch (IllegalStateException e) {
            // Fehlerbehandlung für ungültige Benutzer-ID
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Ungültige Benutzer-ID oder Fehler beim Löschen.");
        }
    }


    @GetMapping("/user/{userId}")
    // assuming that the User ID is handed down from the frontend
    public ResponseEntity<ApplicationFormDTO> getMyApplicationForm(@PathVariable Long userId) {
       ApplicationFormDTO applicationFormDTO = applicationFormService.getApplicationFormByUserId(userId);

       // check whether form is valid
       if (applicationFormDTO == null) {
           return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
       }

       // Return a response entity with HTTP status 200 (okay) and set the location header to the application form's ID.
       // Include the created applicationFormDTO in the response body.
       URI location = ServletUriComponentsBuilder
               .fromCurrentRequest()
               .path("/{id}")
               .buildAndExpand(applicationFormDTO.getApplicationId())
               .toUri();
       return ResponseEntity.created(location).body(applicationFormDTO);
    }

    // Returning all application forms without a URI.
    @GetMapping("/applications-overview")
    public ResponseEntity<List<ApplicationFormDTO_Lightweight>> getOverviewAllApplicationForms() {
        List<ApplicationFormDTO_Lightweight> applicationFormDTOS = applicationFormService.getOverviewOfAllApplicationForms();
        if (applicationFormDTOS.isEmpty()) {
            // Returns empty list when there aren't any application forms
            return ResponseEntity.ok(Collections.emptyList());
        }
        return ResponseEntity.ok().contentType(MediaType.APPLICATION_JSON).body(applicationFormDTOS);
    }

    // Saving edited application form after student adjusted it was flagged by the supervisor
    @PutMapping("/{applicationId}")
    public ResponseEntity<ApplicationFormDTO> updateFlaggedApplicationForm(@PathVariable Long applicationId, @RequestBody ApplicationFormDTO applicationFormDTO) {
        try {
            applicationFormService.saveEditedApplicationForm(applicationId, applicationFormDTO);

            // Return response entity
            URI location = ServletUriComponentsBuilder
                    .fromCurrentRequest()
                    .path("/{applicationId}")
                    .buildAndExpand(applicationFormDTO.getApplicationId())
                    .toUri();

            return ResponseEntity.created(location).body(applicationFormDTO);
        } catch (IllegalStateException e) {
            // When application is not found, return 400 bad request
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(applicationFormDTO);
        }
    }

    /*
     Retrieves the status of a specific application form for a given user.
     * @param id the unique identifier of the application form
     * @param userId the unique identifier of the user requesting the status
     * @return ResponseEntity containing the application status or an appropriate error message
     */
    @GetMapping("/{id}/status")
    public ResponseEntity<String> getApplicationStatus(@PathVariable Long id, @RequestParam Long userId) {
        try {
            // Call the service to get the status of the application form
            String status = applicationFormService.getApplicationStatus(id, userId);

            // Return the status with HTTP 200 OK
            return ResponseEntity.ok(status);
        } catch (IllegalArgumentException e) {
            // If the application form is not found, return HTTP 404 Not Found
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (IllegalStateException e) {
            // If the user is not allowed to see the application form, return HTTP 403 Forbidden
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(e.getMessage());
        } catch (Exception e) {
            // For any unexpected errors, return HTTP 500 Internal Server Error
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Interner Server-Fehler");
        }
    }

    // Application is accepted by supervisor which leads to a change in the application form status.
    @PostMapping("/application-forms/{id}/accept")
    public ResponseEntity<String> acceptApplication(@PathVariable Long id, @RequestBody ApplicationFormDTO applicationFormDTO) {
        try {
            // Call on service method
            applicationFormService.acceptApplication(id);

            // Return a success message
            URI location = ServletUriComponentsBuilder
                    .fromCurrentRequest()
                    .path("/{id}")
                    .buildAndExpand(applicationFormDTO.getApplicationId())
                    .toUri();
            return ResponseEntity.created(location).body("Der Antrag wurde erfolgreich abgelehnt.");
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    // Application is accepted by supervisor which leads to a change in the application form status.
    @PostMapping("/{id}/status")
    public ResponseEntity<String> rejectApplication(@PathVariable Long userId, @RequestBody ApplicationFormDTO applicationFormDTO) {
        try {
            // Call on service method
            applicationFormService.rejectApplication(userId, applicationFormDTO);

            // Return a success message
            URI location = ServletUriComponentsBuilder
                    .fromCurrentRequest()
                    .path("/{id}")
                    .buildAndExpand(applicationFormDTO.getApplicationId())
                    .toUri();
            return ResponseEntity.created(location).body("Der Antrag wurde erfolgreich abgelehnt.");
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }
}