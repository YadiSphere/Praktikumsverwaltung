package applicationForm.controller;

import applicationForm.dto.ApplicationFormDTO;
import applicationForm.repository.ApplicationFormRepository;
import applicationForm.service.ApplicationFormService;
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

    @Autowired
    public ApplicationFormController(ApplicationFormService applicationFormService, ApplicationFormRepository applicationFormRepository) {
        this.applicationFormService = applicationFormService;
        this.applicationFormRepository = applicationFormRepository;
    }

   @PostMapping(path = "/application_forms")
   public ResponseEntity<ApplicationFormDTO> createApplicationForm(@Valid @RequestBody ApplicationFormDTO applicationFormDTO) {
        ApplicationFormDTO createdApplicationFormDTO = applicationFormService.saveApplicationForm(applicationFormDTO);
        URI location = ServletUriComponentsBuilder
               .fromCurrentRequest()
               .path("/{id}")
               .buildAndExpand(createdApplicationFormDTO.getId())
               .toUri();

        // Return a ResponseEntity with HTTP status 201 (Created), set the Location header to the new resource's URI,
        // and include the created ApplicationFormDTO in the response body
        return ResponseEntity.status(HttpStatus.CREATED).body(createdApplicationFormDTO);

   }
}
