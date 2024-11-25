package applicationForm.service;

import applicationForm.dto.ApplicationFormDTO;
import applicationForm.entity.ApplicationForm;
import applicationForm.enums.ApplicationStatus;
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

    //status also has to be implemented in the applicationFormDTO
    //in further implementations it’d be better to have a more profound method to set status. this...
    //method can prob be reused for different functionalities like "edit"...
    public ApplicationFormDTO saveApplicationForm(ApplicationFormDTO applicationFormDTO){
        ApplicationForm applicationForm = mapDTOToEntity(applicationFormDTO);
        applicationForm.setApplicationStatus(ApplicationStatus.RECEIVED);
        ApplicationForm savedApplicationForm = applicationFormRepository.save(applicationForm);
        return entityToDTO(savedApplicationForm);
    }

    private ApplicationForm mapDTOToEntity(ApplicationFormDTO applicationFormDTO) {
        return new ApplicationForm(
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
    }

    private ApplicationFormDTO entityToDTO(ApplicationForm applicationForm) {
        return new ApplicationFormDTO(
                applicationForm.getName(),
                applicationForm.getMatriculationNumber(),
                applicationForm.getBirthDate(),
                applicationForm.getAddressStudent(),
                applicationForm.getPostalCodeStudent(),
                applicationForm.getCityStudent(),
                applicationForm.getPhoneNumberStudent(),
                applicationForm.getEmailStudent(),
                applicationForm.getInternshipOfficer(),
                applicationForm.getSemester(),
                applicationForm.getTypeOfSemester(),
                applicationForm.getTitleOfPracticalCourses(),
                applicationForm.getDeclarationOfCompletePerformanceRecords(),
                applicationForm.getMissingPerformanceRecords(),
                applicationForm.getApplicationForExceptionalApproval(),
                applicationForm.getInternshipCompany(),
                applicationForm.getAddressCompany(),
                applicationForm.getPostalCodeCompany(),
                applicationForm.getCityCompany(),
                applicationForm.getInternshipOfficerCompany(),
                applicationForm.getPhoneNumberCompany(),
                applicationForm.getEmailCompany(),
                applicationForm.getBeginningOfInternshipDate(),
                applicationForm.getEndOfInternshipDate(),
                applicationForm.getFieldOfApplication(),
                applicationForm.getScopeOfDuties(),
                applicationForm.getApplicationStatus());
    }
}
