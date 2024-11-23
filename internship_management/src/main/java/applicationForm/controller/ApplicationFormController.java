package applicationForm.controller;

import applicationForm.entity.ApplicationForm;
import applicationForm.service.ApplicatonFormService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(path="api/application-forms")
public class ApplicationFormController {

    private final ApplicatonFormService applicatonFormService;

    @Autowired
    public ApplicationFormController(ApplicatonFormService applicatonFormService) {
        this.applicatonFormService = applicatonFormService;
    }

    @GetMapping
    public List<ApplicationForm> getApplicationForms(){
        return applicatonFormService.getApplicatonForms();
    }
}
