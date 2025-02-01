package com.internship_management.internship_management.services;

import com.internship_management.internship_management.dto.ApplicationFormDTO;
import com.internship_management.internship_management.dto.ApplicationFormDTO_Lightweight;
import com.internship_management.internship_management.entities.ApplicationForm;
import com.internship_management.internship_management.entities.User;
import com.internship_management.internship_management.enums.ApplicationStatus;
import com.internship_management.internship_management.repositories.ApplicationFormRepository;
import com.internship_management.internship_management.repositories.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ApplicationFormService {

    private final ApplicationFormRepository applicationFormRepository;
    private final UserRepository userRepository;

    Logger logger = LoggerFactory.getLogger(getClass());

    @Autowired
    public ApplicationFormService(ApplicationFormRepository applicationFormRepository, UserRepository userRepository) {
        this.applicationFormRepository = applicationFormRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public ApplicationFormDTO saveApplicationForm(ApplicationFormDTO applicationFormDTO, Long user_id){

        User user = userRepository.findById(user_id)
                .orElseThrow(() -> new IllegalArgumentException("Benutzer nicht gefunden"));

        if (applicationFormRepository.findByUser_UserId(user_id).isPresent()) {
            throw new IllegalStateException("Ein aktueller Antrag existiert bereits.");
        }

        ApplicationForm applicationForm = mapDTOToEntity(applicationFormDTO);
        applicationForm.setStatus(ApplicationStatus.RECEIVED);
        applicationForm.setUser(user);

        ApplicationForm savedApplicationForm = applicationFormRepository.save(applicationForm);
        return mapEntityToDTO(savedApplicationForm);
    }

    public ApplicationForm mapDTOToEntity(ApplicationFormDTO applicationFormDTO) {
        return new ApplicationForm(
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
                applicationFormDTO.getEmploymentStructure(),
                applicationFormDTO.getHrsPerWeek(),
                applicationFormDTO.getFieldOfApplication(),
                applicationFormDTO.getScopeOfDuties());
    }

    public ApplicationFormDTO mapEntityToDTO(ApplicationForm applicationForm) {
        return new ApplicationFormDTO(
                applicationForm.getApplicationId(),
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
                applicationForm.getEmploymentStructure(),
                applicationForm.getHrsPerWeek(),
                applicationForm.getFieldOfApplication(),
                applicationForm.getScopeOfDuties(),
                applicationForm.getStatus(),
                applicationForm.getComments());
    }

    public ApplicationFormDTO_Lightweight mapEntityToLightweightDTO(ApplicationForm applicationForm) {
        return new ApplicationFormDTO_Lightweight(
                applicationForm.getFirstName(),
                applicationForm.getLastName(),
                applicationForm.getMatriculationNumber(),
                applicationForm.getSemester(),
                applicationForm.getStatus()
        );
    }

    @Transactional(readOnly = true)
    public ApplicationFormDTO getApplicationFormByUserId(Long user_id){
        Optional<ApplicationForm> applicationForm = applicationFormRepository.findByUser_UserId(user_id);
        if (applicationForm.isEmpty()) {
            return null;
        }
        return mapEntityToDTO(applicationForm.orElse(null));
    }

    @Transactional
    public ApplicationFormDTO getApplicationFormByApplicationId(Long application_id){
        Optional<ApplicationForm> applicationForm = applicationFormRepository.findById(application_id);
        if (applicationForm.isEmpty()) {
            return null;
        }
        return mapEntityToDTO(applicationForm.orElse(null));
    }

    @Transactional
    public ApplicationStatus getApplicationStatusByApplicationId(Long application_id){
        ApplicationFormDTO applicationFormDTO = getApplicationFormByApplicationId(application_id);
        if (applicationFormDTO == null) {
            return null;
        }
        logger.info("Status von applicationFormDTO: ", application_id, applicationFormDTO.getStatus());
        return applicationFormDTO.getStatus();
    }

    @Transactional
    public void deleteApplicationForm(ApplicationForm updatedApplicationForm) {
        updatedApplicationForm.setStatus(ApplicationStatus.DELETED);
    }

    // Method allows supervisor to see all relevant applications.
    // Relevant applications have either one of these statuses: received, flagged, declined
    // Overview included: name, matriculation no., status of application, semester
    public List<ApplicationFormDTO_Lightweight> getAllApplicationForms(){
        List<ApplicationForm> applicationForms = applicationFormRepository.findAll();
        return applicationForms.stream()
                .filter(applicationForm -> applicationForm.getStatus() == ApplicationStatus.RECEIVED
                        || applicationForm.getStatus() == ApplicationStatus.FLAGGED
                        || applicationForm.getStatus() == ApplicationStatus.DECLINED)
                .map(this::mapEntityToLightweightDTO)
                .collect(Collectors.toList());
    }

    //Method that fetches a student's applications for their own overview
/*
    public List<ApplicationFormDTO_Lightweight> getMyApplicationForms(Long user_id){
        User user = applicationFormRepository.findById(user_id);
        List<ApplicationForm> applicationForms = applicationFormRepository.findByUserId(user);
        return applicationForms.stream()
                .filter(applicationForm -> applicationForm.getStatus() == ApplicationStatus.RECEIVED
                        || applicationForm.getStatus() == ApplicationStatus.FLAGGED
                        || applicationForm.getStatus() == ApplicationStatus.DECLINED)
                .map(this::mapEntityToLightweightDTO)
                .collect(Collectors.toList());
    }
*/

    // Allow student to edit form after it was flagged
    public void saveEditedApplicationForm(Long applicationId, ApplicationFormDTO applicationFormDTO) {
        // Check whether application exists
        if (applicationId == null) {
            return;
        }

        ApplicationForm applicationForm = mapDTOToEntity(applicationFormDTO);

        // Check whether application is flagged
        if (applicationFormRepository.findStatusByApplicationId(applicationId) == ApplicationStatus.FLAGGED) {
            // Status changes from 'FLAGGED'
            applicationForm.setStatus(ApplicationStatus.RECEIVED);
            // Updated form is saved
            applicationFormRepository.save(applicationForm);
        }
        mapEntityToDTO(applicationForm);
    }

    /**
     * Flags an application form by setting its status to "FLAGGED" and adding comments from the supervisor.
     *
     * @param applicationId The unique identifier of the application form to be flagged.
     * @param applicationFormDTO Contains the comments that explain why the application form is flagged.
     * @return The updated application form after it has been flagged.
     * @throws IllegalArgumentException if the application form is not found or if the application is already accepted.
     */
    public ApplicationForm flagApplicationForm(Long applicationId, ApplicationFormDTO applicationFormDTO) {

        // Retrieve the application form from the repository using the provided ID.
        // If the form is not found, throw an exception with an error message.
        ApplicationForm applicationForm = applicationFormRepository.findById(applicationId)
                .orElseThrow(() -> new IllegalArgumentException("Antragsformular nicht gefunden."));

        // Check if the application form has already been accepted.
        // If so, throw an exception because accepted applications cannot be flagged.
        if(applicationForm.getStatus() == ApplicationStatus.ACCEPTED){
            throw new IllegalArgumentException("Der Antrag kann nicht bemängelt werden, weil er sich bereits in genehmigtem Zustand befindet.");
        }

        // Set the status of the application form to "FLAGGED".
        applicationForm.setStatus(ApplicationStatus.FLAGGED);

        // Add the comments from the DTO to the application form to explain the flagging reason.
        applicationForm.setComments(applicationFormDTO.getComments());

        // Save the updated application form back to the repository and return it.
        return applicationFormRepository.save(applicationForm);
    }

    /**
     * Changes the application status to 'declined' after the supervisor clicked on the corresponding button in the frontend.
     *
     * @param applicationId
     * @return
     */
    public ApplicationFormDTO rejectApplication(Long applicationId) {
        ApplicationForm applicationForm = applicationFormRepository.findByApplicationId(applicationId);

        if (applicationFormRepository.findStatusByApplicationId(applicationId) == ApplicationStatus.ACCEPTED) {
            throw new IllegalArgumentException("Antrag bereits genehmigt.");
        } else if (applicationFormRepository.findStatusByApplicationId(applicationId) == ApplicationStatus.DECLINED) {
            throw new IllegalArgumentException("Antrag bereits abgelehnt.");
        } else if (applicationFormRepository.findStatusByApplicationId(applicationId) == ApplicationStatus.RECEIVED) {
            applicationForm.setStatus(ApplicationStatus.DECLINED);
        } else if (applicationFormRepository.findStatusByApplicationId(applicationId) == ApplicationStatus.FLAGGED) {
            throw new IllegalArgumentException("Antrag bereits bemängelt.");
        } else {
            throw new UnsupportedOperationException("Die Anfrage konnte nicht verarbeitet werden.");
        }
        return mapEntityToDTO(applicationForm);
    }
}


