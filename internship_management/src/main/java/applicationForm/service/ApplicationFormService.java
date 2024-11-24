package applicationForm.service;

import applicationForm.dto.ApplicationFormDTO;
import applicationForm.entity.ApplicationForm;
import applicationForm.repository.ApplicationFormRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ApplicationFormService {

    private final ApplicationFormRepository applicationFormRepository;

    @Autowired
    public ApplicationFormService(ApplicationFormRepository applicationFormRepository) {
        this.applicationFormRepository = applicationFormRepository;
    }

    public ApplicationForm create(ApplicationFormDTO applicationFormDTO) {
        ApplicationForm applicationForm = new ApplicationForm(
                applicationFormDTO.getName(),
                applicationFormDTO.getMatriculationNumber(),
                applicationFormDTO.getBirthDate(),
                applicationFormDTO.getAddressStudent(),
                applicationFormDTO.getPostalCodeStudent(),
                applicationFormDTO.getCityStudent(),
                applicationFormDTO.getPhoneNumberStudent(),
                applicationFormDTO.getEmailStudent(),
                applicationFormDTO.getInternshipOfficer(),
                applicationFormDTO.getSemester(),
                applicationFormDTO.getTypeOfSemester(),
                applicationFormDTO.getTitleOfPracticalCourses(),
                applicationFormDTO.getDeclarationOfCompletePerformanceRecords(),
                applicationFormDTO.getMissingPerformanceRecords(),
                applicationFormDTO.getApplicationForExceptionalApproval(),
                applicationFormDTO.getInternshipCompany(),
                applicationFormDTO.getAddressCompany(),
                applicationFormDTO.getPostalCodeCompany(),
                applicationFormDTO.getCityCompany(),
                applicationFormDTO.getInternshipOfficerCompany(),
                applicationFormDTO.getPhoneNumberCompany(),
                applicationFormDTO.getEmailCompany(),
                applicationFormDTO.getBeginningOfInternshipDate(),
                applicationFormDTO.getEndOfInternshipDate(),
                applicationFormDTO.getFieldOfApplication(),
                applicationFormDTO.getScopeOfDuties());

        return applicationFormRepository.save(applicationForm);
    }



}
