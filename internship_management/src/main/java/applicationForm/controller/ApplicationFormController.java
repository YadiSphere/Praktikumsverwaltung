package applicationForm.controller;

import applicationForm.dto.ApplicationFormDTO;
import applicationForm.entities.ApplicationForm;
import applicationForm.repositories.ApplicationFormRepository;
import applicationForm.repositories.UserRepository;
import applicationForm.services.ApplicationFormService;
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


   @PostMapping("/{id}")
   public ResponseEntity<ApplicationFormDTO> deleteApplicationForm(Long formId, Long userId) {
       ApplicationFormDTO applicationFormDTO = applicationFormService.getApplicationFormByUserId(userId);
       try {
           ApplicationForm updatedApplicationForm = applicationFormRepository.findByApplicationFormId(formId);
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
   public ResponseEntity<ApplicationFormDTO> getMyApplicationForm(Long userId) {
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
        } catch (SecurityException e) {
            // If the user is not allowed to see the application form, return HTTP 403 Forbidden
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(e.getMessage());
        } catch (Exception e) {
            // For any unexpected errors, return HTTP 500 Internal Server Error
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Internal server error");
        }
    }
}
