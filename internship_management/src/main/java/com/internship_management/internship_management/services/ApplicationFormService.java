package com.internship_management.internship_management.services;

import com.internship_management.internship_management.dto.ApplicationFormDTO;
import com.internship_management.internship_management.dto.HolidaysResponseDTO;
import com.internship_management.internship_management.entities.ApplicationForm;
import com.internship_management.internship_management.entities.User;
import com.internship_management.internship_management.enums.ApplicationStatus;
import com.internship_management.internship_management.repositories.ApplicationFormRepository;
import com.internship_management.internship_management.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Collectors;

@Service
public class ApplicationFormService {

    private final ApplicationFormRepository applicationFormRepository;
    private final UserRepository userRepository;

    //Minimum of hours that need to be worked during the internship.
    private final double requiredWorkingHrsInternship = 680;

    @Autowired
    public ApplicationFormService(ApplicationFormRepository applicationFormRepository, UserRepository userRepository) {
        this.applicationFormRepository = applicationFormRepository;
        this.userRepository = userRepository;
    }

    /**
     * @param applicationFormDTO
     * @param user_id
     * @return DTO of application form if the required working hours are fulfilled
     */
    @Transactional
    public ApplicationFormDTO saveApplicationForm(ApplicationFormDTO applicationFormDTO, Long user_id) {
        User user = userRepository.findById(user_id)
                .orElseThrow(() -> new IllegalArgumentException("Benutzer nicht gefunden"));

        if (applicationFormRepository.findByUser_UserId(user_id).isPresent()) {
            throw new IllegalStateException("Ein aktueller Antrag existiert bereits.");
        }

        if(requiredWorkingHrsFulfilled(applicationFormDTO)) {
            ApplicationForm applicationForm = mapDTOToEntity(applicationFormDTO);
            applicationForm.setStatus(ApplicationStatus.RECEIVED);
            applicationForm.setUser(user);
            ApplicationForm savedApplicationForm = applicationFormRepository.save(applicationForm);
            return mapEntityToDTO(savedApplicationForm);
        } else {
            throw new IllegalStateException("Das Minimum von 680 Arbeitsstunden wird nicht erreicht.");
        }

    }

    //Helper method for saveApplicationForm() to check whether minimum of 680 working hrs is fulfilled.
    public boolean requiredWorkingHrsFulfilled(ApplicationFormDTO applicationFormDTO) {
        double hrsWorkedPerDay = applicationFormDTO.getHrsPerWeek() / 5.0;
        double totalWorkedHrsDuringInternship = allWorkingDaysInternship(applicationFormDTO) * hrsWorkedPerDay;

        System.out.println("Arbeitsstunden pro Tag: " + hrsWorkedPerDay); // Debug-Log
        System.out.println("Gesamtarbeitsstunden: " + totalWorkedHrsDuringInternship); // Debug-Log

        return totalWorkedHrsDuringInternship >= requiredWorkingHrsInternship;
    }

    //Calculate total days worked during the student's internship.
    public double allWorkingDaysInternship(ApplicationFormDTO applicationFormDTO) {
        LocalDate beginningOfInternship = applicationFormDTO.getBeginningOfInternshipDate();
        LocalDate endOfInternship = applicationFormDTO.getEndOfInternshipDate();

        if (beginningOfInternship == null || endOfInternship == null) {
            throw new IllegalArgumentException("Start- oder Enddatum des Praktikums ist null.");
        }

        if (beginningOfInternship.isAfter(endOfInternship)) {
            throw new IllegalArgumentException("Das Startdatum liegt nach dem Enddatum.");
        }

        Predicate<LocalDate> isWeekend = date -> date.getDayOfWeek() == DayOfWeek.SATURDAY || date.getDayOfWeek() == DayOfWeek.SUNDAY;
        List<LocalDate> businessDays = beginningOfInternship.datesUntil(endOfInternship.plusDays(1))
                .filter(isWeekend.negate())
                .collect(Collectors.toList());

        //List<LocalDate> holidays = findAllHolidays(beginningOfInternship, endOfInternship);

        //businessDays.removeAll(holidays);

        return businessDays.size();
    }


    //Determine public holidays.
    public List<LocalDate> findAllHolidays(LocalDate beginningOfInternship, LocalDate endOfInternship){
        try{
            //Get info from Feiertage API
            String url = String.format("https://get.api-feiertage.de?years=%d,%d&all_states=1", beginningOfInternship.getYear(), endOfInternship.getYear());
            WebClient webClient = WebClient.builder().baseUrl(url).build();

            //Call API
            HolidaysResponseDTO[] response = webClient.get()
                    .retrieve()
                    .bodyToMono(HolidaysResponseDTO[].class)
                    .block();

            //Filter for holidays during the internship.
            return List.of(response).stream()
                    .map(HolidaysResponseDTO::getDate)
                    //Exclude all holidays before or after internship period.
                    .filter(date -> !date.isBefore(beginningOfInternship) && !date.isAfter(endOfInternship))
                    .collect(Collectors.toList());
        } catch (Exception e) {
            throw new IllegalStateException("Fehler beim Abrufen der Feiertage: " + e.getMessage());
        }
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

    public ApplicationFormDTO mapEntityToSmallerDTO(ApplicationForm applicationForm) {
        return new ApplicationFormDTO(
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
    public void deleteApplicationForm(ApplicationForm updatedApplicationForm) {
        updatedApplicationForm.setStatus(ApplicationStatus.DELETED);
    }

    // Method allows supervisor to see all relevant applications.
    // Relevant applications have either one of these statuses: received, flagged, declined
    // Overview included: name, matriculation no., status of application, semester
    public List<ApplicationFormDTO> getAllApplicationForms(){
        List<ApplicationForm> applicationForms = applicationFormRepository.findAll();
        return applicationForms.stream()
                .filter(applicationForm -> applicationForm.getStatus() == ApplicationStatus.RECEIVED
                || applicationForm.getStatus() == ApplicationStatus.FLAGGED
                || applicationForm.getStatus() == ApplicationStatus.DECLINED)
                .map(this::mapEntityToSmallerDTO)
                .collect(Collectors.toList());
    }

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
     * @param id The unique identifier of the application form to be flagged.
     * @param applicationFormDTO Contains the comments that explain why the application form is flagged.
     * @return The updated application form after it has been flagged.
     * @throws IllegalArgumentException if the application form is not found or if the application is already accepted.
     */
    public ApplicationForm flagApplicationForm(Long id, ApplicationFormDTO applicationFormDTO) {

        // Retrieve the application form from the repository using the provided ID.
        // If the form is not found, throw an exception with an error message.

        ApplicationForm applicationForm = applicationFormRepository.findById(id)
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
}