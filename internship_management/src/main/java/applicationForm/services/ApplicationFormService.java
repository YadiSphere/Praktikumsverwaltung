package applicationForm.services;

import applicationForm.dto.ApplicationFormDTO;
import applicationForm.entities.ApplicationForm;
import applicationForm.entities.User;
import applicationForm.enums.ApplicationStatus;
import applicationForm.repositories.ApplicationFormRepository;
import applicationForm.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ApplicationFormService {

    private final ApplicationFormRepository applicationFormRepository;
    private final UserRepository userRepository;

    @Autowired
    public ApplicationFormService(ApplicationFormRepository applicationFormRepository, UserRepository userRepository) {
        this.applicationFormRepository = applicationFormRepository;
        this.userRepository = userRepository;
    }

    public ApplicationFormDTO saveApplicationForm(ApplicationFormDTO applicationFormDTO, Long userId){

        User user = (User) userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("Benutzer nicht gefunden"));

        if (applicationFormRepository.findByUserId(userId).isPresent()) {
            throw new IllegalStateException("Ein aktueller Antrag existiert bereits.");
        }

        ApplicationForm applicationForm = mapDTOToEntity(applicationFormDTO);
        applicationForm.setApplicationStatus(ApplicationStatus.RECEIVED);
        applicationForm.setUser(user);

        ApplicationForm savedApplicationForm = applicationFormRepository.save(applicationForm);
        return entityToDTO(savedApplicationForm);
    }

    public ApplicationForm mapDTOToEntity(ApplicationFormDTO applicationFormDTO) {
        return new ApplicationForm(
                applicationFormDTO.getId(),
                applicationFormDTO.getFirstName(),
                applicationFormDTO.getLastName(),
                applicationFormDTO.getMatriculationNumber(),
                applicationFormDTO.getBirthDate(),
                applicationFormDTO.getAddressStudent(),
                applicationFormDTO.getPostalCodeAndCityStudent(),
                applicationFormDTO.getPhoneNumberStudent(),
                applicationFormDTO.getEmailStudent(),
                applicationFormDTO.getSupervisor(),
                applicationFormDTO.getSemester(),
                applicationFormDTO.getTypeOfSemester(),
                applicationFormDTO.getTitleOfPracticalCourses(),
                applicationFormDTO.getDeclarationOfCompletePerformanceRecords(),
                applicationFormDTO.getMissingPerformanceRecords(),
                applicationFormDTO.getApplicationForExceptionalApproval(),
                applicationFormDTO.getInternshipCompany(),
                applicationFormDTO.getAddressCompany(),
                applicationFormDTO.getPostalCodeAndCityCompany(),
                applicationFormDTO.getPersonOfContact(),
                applicationFormDTO.getPhoneNumberCompany(),
                applicationFormDTO.getEmailCompany(),
                applicationFormDTO.getBeginningOfInternshipDate(),
                applicationFormDTO.getEndOfInternshipDate(),
                applicationFormDTO.getFieldOfApplication(),
                applicationFormDTO.getScopeOfDuties());
    }

    public ApplicationFormDTO entityToDTO(ApplicationForm applicationForm) {
        return new ApplicationFormDTO(
                applicationForm.getId(),
                applicationForm.getFirstName(),
                applicationForm.getLastName(),
                applicationForm.getMatriculationNumber(),
                applicationForm.getBirthDate(),
                applicationForm.getAddressStudent(),
                applicationForm.getPostalCodeAndCityStudent(),
                applicationForm.getPhoneNumberStudent(),
                applicationForm.getEmailStudent(),
                applicationForm.getSupervisor(),
                applicationForm.getSemester(),
                applicationForm.getTypeOfSemester(),
                applicationForm.getTitleOfPracticalCourses(),
                applicationForm.getDeclarationOfCompletePerformanceRecords(),
                applicationForm.getMissingPerformanceRecords(),
                applicationForm.getApplicationForExceptionalApproval(),
                applicationForm.getInternshipCompany(),
                applicationForm.getAddressCompany(),
                applicationForm.getPostalCodeAndCityCompany(),
                applicationForm.getPersonOfContact(),
                applicationForm.getPhoneNumberCompany(),
                applicationForm.getEmailCompany(),
                applicationForm.getBeginningOfInternshipDate(),
                applicationForm.getEndOfInternshipDate(),
                applicationForm.getFieldOfApplication(),
                applicationForm.getScopeOfDuties(),
                applicationForm.getApplicationStatus());
    }

    public ApplicationFormDTO getApplicationFormByUserId(Long userId){
        Optional<ApplicationForm> applicationForm = applicationFormRepository.findByUserId(userId);
        if (applicationForm.isEmpty()) {
            return null;
        }
        return entityToDTO(applicationForm.orElse(null));
    }

    public void deleteApplicationForm(ApplicationForm updatedApplicationForm) {
        updatedApplicationForm.setApplicationStatus(ApplicationStatus.DELETED);
        applicationFormRepository.save(updatedApplicationForm);
    }


/*
 Retrieves the status of an application form for a specific user.
 * @param formId the unique identifier of the application form
 * @param userId the unique identifier of the user requesting the status
 * @return the status of the application form as a string
 * @throws IllegalArgumentException if the application form is not found
 * @throws IllegalStateException if the application form does not belong to the given user

 */

    public String getApplicationStatus(Long formId, Long userId) {
        // Get the application form from the repository using its ID
        ApplicationForm applicationForm = applicationFormRepository.findByApplicationFormId(formId);

        // If the application form is not found, throw an error
        if (applicationForm == null) {
            throw new IllegalArgumentException("Application form not found");
        }

        // Check if the application form belongs to the given user
        if (!applicationForm.getUser().getId().equals(userId)) {
            throw new IllegalStateException("This application form does not belong to the user");
        }

        // Return the status of the application form
        return applicationForm.getApplicationStatus().name();
    }
}
