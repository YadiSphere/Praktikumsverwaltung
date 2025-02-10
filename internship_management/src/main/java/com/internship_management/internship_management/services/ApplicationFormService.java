package com.internship_management.internship_management.services;

import com.internship_management.internship_management.dto.ApplicationFormDTO;
import com.internship_management.internship_management.dto.ApplicationFormDTO_Lightweight;
import com.internship_management.internship_management.entities.ApplicationForm;
import com.internship_management.internship_management.entities.User;
import com.internship_management.internship_management.enums.ApplicationStatus;
import com.internship_management.internship_management.repositories.ApplicationFormRepository;
import com.internship_management.internship_management.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service class for handling application forms.
 * <p>
 * This class is responsible for processing, storing, and retrieving application forms
 * and their statuses. It interacts with the database via {@link ApplicationFormRepository}
 * and manages user-related application data via {@link UserRepository}.
 * </p>
 */
@Service
public class ApplicationFormService {

    private final ApplicationFormRepository applicationFormRepository;
    private final UserRepository userRepository;

    /**
     * Constructs an {@code ApplicationFormService} with the required repositories.
     *
     * @param applicationFormRepository Repository for application form data.
     * @param userRepository            Repository for user data.
     */
    @Autowired
    public ApplicationFormService(ApplicationFormRepository applicationFormRepository, UserRepository userRepository) {
        this.applicationFormRepository = applicationFormRepository;
        this.userRepository = userRepository;
    }

    /**
     * Saves an application form for a given user.
     *
     * @param applicationFormDTO The DTO containing application details.
     * @param user_id            The ID of the user submitting the application.
     * @return The saved application form as a DTO.
     * @throws IllegalArgumentException If the user is not found or has an active application.
     */
    @Transactional
    public ApplicationFormDTO saveApplicationForm(ApplicationFormDTO applicationFormDTO, Long user_id) {
        Optional<User> optionalUser = userRepository.findById(user_id);

        if (optionalUser.isEmpty()) {
            throw new IllegalArgumentException("User nicht gefunden.");
        }

        User user = optionalUser.get();

        if (userHasActiveApplication(user_id)) {
            throw new IllegalArgumentException("User hat bereits aktiven Antrag.");
        }

        ApplicationForm applicationForm = mapDTOToEntity(applicationFormDTO);
        applicationForm.setStatus(ApplicationStatus.RECEIVED);
        applicationForm.setUser(user);

        ApplicationForm savedApplicationForm = applicationFormRepository.save(applicationForm);
        return mapEntityToDTO(savedApplicationForm);
    }

    /**
     * Checks if a user already has an active application.
     *
     * @param user_id The ID of the user.
     * @return {@code true} if the user has an active application, otherwise {@code false}.
     */
    public boolean userHasActiveApplication(Long user_id) {
        Optional<User> optionalUser = userRepository.findById(user_id);
        if (optionalUser.isEmpty()) {
            return false;
        }

        Optional<ApplicationForm> optionalApplicationForm = applicationFormRepository.findById(user_id);
        if (optionalApplicationForm.isEmpty()) {
            return false;
        }

        ApplicationForm applicationForm = optionalApplicationForm.get();
        if (applicationForm.getStatus() == ApplicationStatus.RECEIVED
                || applicationForm.getStatus() == ApplicationStatus.FLAGGED
                || applicationForm.getStatus() == ApplicationStatus.ACCEPTED) {
            return true;
        }
        return false;
    }

    /**
     * Maps an {@link ApplicationFormDTO} to an {@link ApplicationForm} entity.
     *
     * @param applicationFormDTO The DTO containing application data.
     * @return The corresponding application entity.
     */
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
                applicationForm.getApplicationId(),
                applicationForm.getFirstName(),
                applicationForm.getLastName(),
                applicationForm.getMatriculationNumber(),
                applicationForm.getSemester(),
                applicationForm.getStatus()
        );
    }

    /**
     * Retrieves an application form by its ID.
     *
     * @param application_id The application ID.
     * @return The corresponding application DTO, or {@code null} if not found.
     */
    @Transactional
    public ApplicationFormDTO getApplicationFormByApplicationId(Long application_id) {
        Optional<ApplicationForm> applicationForm = applicationFormRepository.findById(application_id);
        if (applicationForm.isEmpty()) {
            return null;
        }
        return mapEntityToDTO(applicationForm.orElse(null));
    }

    /**
     * Retrieves the status of an application by its ID.
     *
     * @param application_id The ID of the application.
     * @return The status of the application, or {@code null} if not found.
     */
    @Transactional
    public ApplicationStatus getApplicationStatusByApplicationId(Long application_id) {
        ApplicationFormDTO applicationFormDTO = getApplicationFormByApplicationId(application_id);
        if (applicationFormDTO == null) {
            return null;
        }
        return applicationFormDTO.getStatus();
    }


    /**
     * Accepts an application if it has not already been accepted or declined.
     *
     * @param applicationForm The application to accept.
     * @throws IllegalArgumentException If the application is already accepted or declined.
     */
    @Transactional
    public void acceptApplication(ApplicationForm applicationForm) {
        //Once a supervisor accepted or rejected a form, they can't change its status anymore.
        if (applicationForm.getStatus() != ApplicationStatus.ACCEPTED || applicationForm.getStatus() != ApplicationStatus.DECLINED) {
            applicationForm.setStatus(ApplicationStatus.ACCEPTED);
        } else {
            throw new IllegalArgumentException("Antrag ist bereit akzeptiert oder abgelehnt.");
        }
    }


    /**
     * /**
     * Deletes an application form by marking it as "DELETED".
     *
     * @param updatedApplicationForm The application form to delete.
     */

    @Transactional
    public void deleteApplicationForm(ApplicationForm updatedApplicationForm) {
        updatedApplicationForm.setStatus(ApplicationStatus.DELETED);
    }

    /**
     * Retrieves a list of all relevant applications.
     * <p>
     * Applications with statuses "RECEIVED", "FLAGGED", or "DECLINED" are included.
     * </p>
     *
     * @return A list of lightweight application DTOs.
     */
    public List<ApplicationFormDTO_Lightweight> getAllApplicationForms() {
        List<ApplicationForm> applicationForms = applicationFormRepository.findAll();
        return applicationForms.stream()
                .filter(applicationForm -> !applicationForm.getStatus().equals(ApplicationStatus.DELETED))
                .map(this::mapEntityToLightweightDTO)
                .collect(Collectors.toList());
    }


    /**
     * Retrieves a student's applications for their own overview.
     *
     * @param user_id The ID of the student.
     * @return A list of lightweight application DTOs.
     */
    public List<ApplicationFormDTO_Lightweight> getMyApplicationForms(Long user_id) {
        // logger.debug("Abrufen der Application Forms für user_id: {}", user_id);

        List<ApplicationForm> applicationForms = applicationFormRepository.findByUser_UserId(user_id);

        //logger.debug("Anzahl der gefundenen Application Forms: {}", applicationForms.size());

        return applicationForms.stream()
                .map(this::mapEntityToLightweightDTO)
                .collect(Collectors.toList());
    }


    // Allow student to edit form after it was flagged
    @Transactional
    public void saveEditedApplicationForm(Long applicationId, ApplicationFormDTO applicationFormDTO) {
        Optional<ApplicationForm> existingApplicationOpt = applicationFormRepository.findById(applicationId);

        if (existingApplicationOpt.isEmpty()) {
            throw new IllegalArgumentException("Antrag wurde nicht gefunden.");
        }

        ApplicationForm existingApplication = existingApplicationOpt.get();

        if (existingApplication.getStatus() == ApplicationStatus.FLAGGED) {
            existingApplication.setStatus(ApplicationStatus.RECEIVED);

            existingApplication.setFirstName(applicationFormDTO.getFirstName());
            existingApplication.setLastName(applicationFormDTO.getLastName());
            existingApplication.setMatriculationNumber(applicationFormDTO.getMatriculationNumber());
            existingApplication.setBirthDate(applicationFormDTO.getBirthDate());
            existingApplication.setAddressStudent(applicationFormDTO.getAddressStudent());
            existingApplication.setPostalCodeAndCityStudent(applicationFormDTO.getPostalCodeAndCityStudent());
            existingApplication.setPhoneNumberStudent(applicationFormDTO.getPhoneNumberStudent());
            existingApplication.setEmailStudent(applicationFormDTO.getEmailStudent());
            existingApplication.setSupervisor(applicationFormDTO.getSupervisor());
            existingApplication.setSemester(applicationFormDTO.getSemester());
            existingApplication.setTypeOfSemester(applicationFormDTO.getTypeOfSemester());
            existingApplication.setTitleOfPracticalCourses(applicationFormDTO.getTitleOfPracticalCourses());
            existingApplication.setDeclarationOfCompletePerformanceRecords(applicationFormDTO.getDeclarationOfCompletePerformanceRecords());
            existingApplication.setMissingPerformanceRecords(applicationFormDTO.getMissingPerformanceRecords());
            existingApplication.setApplicationForExceptionalApproval(applicationFormDTO.getApplicationForExceptionalApproval());
            existingApplication.setInternshipCompany(applicationFormDTO.getInternshipCompany());
            existingApplication.setAddressCompany(applicationFormDTO.getAddressCompany());
            existingApplication.setPostalCodeAndCityCompany(applicationFormDTO.getPostalCodeAndCityCompany());
            existingApplication.setPersonOfContact(applicationFormDTO.getPersonOfContact());
            existingApplication.setPhoneNumberCompany(applicationFormDTO.getPhoneNumberCompany());
            existingApplication.setEmailCompany(applicationFormDTO.getEmailCompany());
            existingApplication.setBeginningOfInternshipDate(applicationFormDTO.getBeginningOfInternshipDate());
            existingApplication.setEndOfInternshipDate(applicationFormDTO.getEndOfInternshipDate());
            existingApplication.setEmploymentStructure(applicationFormDTO.getEmploymentStructure());
            existingApplication.setHrsPerWeek(applicationFormDTO.getHrsPerWeek());
            existingApplication.setFieldOfApplication(applicationFormDTO.getFieldOfApplication());
            existingApplication.setScopeOfDuties(applicationFormDTO.getScopeOfDuties());
            existingApplication.setComments("Der Antrag wurde von der Studentin erneut zur Überprüfung eingereicht.");

        } else {
            throw new IllegalArgumentException("Antrag kann nicht bearbeitet werden.");
        }
    }


    /**
     * Flags an application form by setting its status to "FLAGGED" and adding comments from the supervisor.
     *
     * @param applicationId The unique identifier of the application form to be flagged.
     * @param comments      Contains the comments that explains why the application form is flagged.
     * @throws IllegalArgumentException if the application form is not found or if the application is already accepted.
     */
    @Transactional
    public void flagApplicationForm(Long applicationId, String comments) {
        // Retrieve the application form from the repository using the provided ID.
        ApplicationForm applicationForm = applicationFormRepository.findById(applicationId)
                .orElseThrow(() -> new IllegalArgumentException("Antragsformular nicht gefunden."));

        // Check if the application form has already been accepted.
        // If so, throw an exception because accepted applications cannot be flagged.
        if (ApplicationStatus.ACCEPTED.equals(applicationForm.getStatus())
                || ApplicationStatus.FLAGGED.equals(applicationForm.getStatus())
                || ApplicationStatus.DECLINED.equals(applicationForm.getStatus())) {
            throw new IllegalArgumentException("Der Antrag kann nicht bemängelt werden, weil er sich bereits in genehmigtem Zustand befindet.");
        }
        // Add the comments from the DTO to the application form to explain the flagging reason.
        applicationForm.setComments(comments);
        // Set the status of the application form to "FLAGGED".
        applicationForm.setStatus(ApplicationStatus.FLAGGED);
    }

    /**
     * Changes the application status to 'declined' after the supervisor clicked on the corresponding button in the frontend.
     *
     * @param applicationForm The object created in the controller method that calls this method.
     *                        The 'status' value in the database is set to 'REJECTED'.
     */
    @Transactional
    public void rejectApplication(ApplicationForm applicationForm) {
        if (applicationForm.getStatus() == ApplicationStatus.RECEIVED) {
            applicationForm.setStatus(ApplicationStatus.DECLINED);
        } else if (applicationForm.getStatus() == ApplicationStatus.ACCEPTED) {
            throw new UnsupportedOperationException("Der Antrag wurde bereits akzeptiert.");
        } else {
            throw new UnsupportedOperationException("Die Anfrage konnte nicht verarbeitet werden.");
        }
    }

}
