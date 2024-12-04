package com.internship_management.internship_management.controller;

import com.internship_management.internship_management.dto.ApplicationFormDTO;
import com.internship_management.internship_management.entities.ApplicationForm;
import com.internship_management.internship_management.repositories.ApplicationFormRepository;
import com.internship_management.internship_management.repositories.UserRepository;
import com.internship_management.internship_management.services.ApplicationFormService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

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
                   .buildAndExpand(createdApplicationFormDTO.getId())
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
   public ResponseEntity<ApplicationFormDTO> deleteApplicationForm(@PathVariable Long id, @RequestParam Long userId) {
       ApplicationFormDTO applicationFormDTO = applicationFormService.getApplicationFormByUserId(userId);
       try {
           ApplicationForm updatedApplicationForm = applicationFormRepository.findByApplicationFormId(id);
           applicationFormService.deleteApplicationForm(updatedApplicationForm);
           applicationFormDTO = applicationFormService.entityToDTO(updatedApplicationForm);
           URI location = ServletUriComponentsBuilder
                   .fromCurrentRequest()
                   .path("/{id}")
                   .buildAndExpand(applicationFormDTO.getId())
                   .toUri();
           return ResponseEntity.created(location).body(applicationFormDTO);
       } catch (IllegalStateException e) {
           // Fehlerbehandlung, wenn der Benutzer nicht gefunden wurde
           return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(applicationFormDTO);
       }
   }

   @GetMapping("/user/{userId}")
   // MIT LARA besprechen: Explizite Nutzer-ID im Request?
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
               .buildAndExpand(applicationFormDTO.getId())
               .toUri();
       return ResponseEntity.created(location).body(applicationFormDTO);
    }

    @GetMapping("/test-db")
    public ResponseEntity<String> testDatabase() {
        try {
            long count = applicationFormRepository.count(); // Zählt die Datensätze in der Tabelle
            return ResponseEntity.ok("Database is connected successfully! Total records: " + count);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to connect to the database: " + e.getMessage());
        }
    }

}
