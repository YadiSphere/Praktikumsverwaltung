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

   @PostMapping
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

   @PostMapping
   public ApplicationForm updateApplicationForm(@Valid @RequestBody ApplicationFormDTO applicationFormDTO) {
       ApplicationForm updatedApplicationForm = applicationFormService.mapDTOToEntity(applicationFormDTO);

       return updatedApplicationForm;
   }

   @PostMapping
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

   @GetMapping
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
}
