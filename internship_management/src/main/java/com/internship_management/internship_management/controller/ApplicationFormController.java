package com.internship_management.internship_management.controller;

import com.internship_management.internship_management.dto.ApplicationFormDTO;
import com.internship_management.internship_management.entities.ApplicationForm;
import com.internship_management.internship_management.repositories.ApplicationFormRepository;
import com.internship_management.internship_management.repositories.UserRepository;
import com.internship_management.internship_management.services.ApplicationFormService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.support.ApplicationObjectSupport;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping(path="/application-forms")
public class ApplicationFormController {

    private final ApplicationFormService applicationFormService;
    private final ApplicationFormRepository applicationFormRepository;
    private final UserRepository userRepository;

    @Autowired
    public ApplicationFormController(ApplicationFormService applicationFormService, ApplicationFormRepository applicationFormRepository, UserRepository userRepository) {
        this.applicationFormService = applicationFormService;
        this.applicationFormRepository = applicationFormRepository;
        this.userRepository = userRepository;
    }

   @PostMapping("/{userId}")
   public ResponseEntity<ApplicationFormDTO> createApplicationForm(@Valid @RequestBody ApplicationFormDTO applicationFormDTO, @PathVariable Long userId) {

       try {
            ApplicationFormDTO createdApplicationFormDTO = applicationFormService.saveApplicationForm(applicationFormDTO, userId);
            URI location = ServletUriComponentsBuilder
                   .fromCurrentRequest()
                   .path("/{id}")
                   .buildAndExpand(createdApplicationFormDTO.getApplication_id())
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

    @DeleteMapping("/{application_id}")
    public ResponseEntity<ApplicationFormDTO> deleteApplicationForm(@PathVariable Long application_id, @RequestParam Long user_id) {
        ApplicationFormDTO applicationFormDTO = applicationFormService.getApplicationFormByUserId(user_id);
        try {
            ApplicationForm updatedApplicationForm = applicationFormRepository.findByApplicationFormId(application_id);
            if (updatedApplicationForm == null) {
                // Return BAD_REQUEST if the application form is not found
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(applicationFormDTO);
            }
            applicationFormService.deleteApplicationForm(updatedApplicationForm);
            applicationFormDTO = applicationFormService.entityToDTO(updatedApplicationForm);
            URI location = ServletUriComponentsBuilder
                    .fromCurrentRequest()
                    .path("/{id}")
                    .buildAndExpand(applicationFormDTO.getApplication_id())
                    .toUri();
            return ResponseEntity.created(location).body(applicationFormDTO);
        } catch (IllegalStateException e) {
            // Error handling when the user is not found
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(applicationFormDTO);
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
               .buildAndExpand(applicationFormDTO.getApplication_id())
               .toUri();
       return ResponseEntity.created(location).body(applicationFormDTO);
    }

    // Returning all application forms without a URI.
    @GetMapping("/applications-overview")
    public ResponseEntity<List<ApplicationFormDTO>> getOverviewAllApplicationForms() {
        List<ApplicationFormDTO> applicationFormDTOS = applicationFormService.getAllApplicationForms();
        if (applicationFormDTOS.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(applicationFormDTOS);
    }

}
