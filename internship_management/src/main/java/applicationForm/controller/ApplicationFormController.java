package applicationForm.controller;

import applicationForm.dto.ApplicationFormDTO;
import applicationForm.repository.ApplicationFormRepository;
import applicationForm.service.ApplicationFormService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path="api/application-form")
public class ApplicationFormController {

    private final ApplicationFormService applicationFormService;
    private final ApplicationFormRepository applicationFormRepository;

    @Autowired
    public ApplicationFormController(ApplicationFormService applicationFormService, ApplicationFormRepository applicationFormRepository) {
        this.applicationFormService = applicationFormService;
        this.applicationFormRepository = applicationFormRepository;
    }

   @PostMapping
   public ResponseEntity<ApplicationFormDTO> createApplicationForm(@RequestBody ApplicationFormDTO applicationFormDTO) {
        return ResponseEntity.ok(applicationFormDTO);
   }


}
