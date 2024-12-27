package com.internship_management.internship_management.services;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.internship_management.internship_management.dto.ApplicationFormDTO;
import com.internship_management.internship_management.dto.ApplicationFormDTO_Lightweight;
import com.internship_management.internship_management.entities.ApplicationForm;
import com.internship_management.internship_management.entities.User;
import com.internship_management.internship_management.enums.ApplicationStatus;
import com.internship_management.internship_management.repositories.ApplicationFormRepository;
import com.internship_management.internship_management.repositories.UserRepository;
import org.apache.catalina.connector.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import org.springframework.web.reactive.function.client.WebClient;


@Service
public class ApplicationFormService {

    private final ApplicationFormRepository applicationFormRepository;
    private final UserRepository userRepository;

    @Autowired
    public ApplicationFormService(ApplicationFormRepository applicationFormRepository, UserRepository userRepository) {
        this.applicationFormRepository = applicationFormRepository;
        this.userRepository = userRepository;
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
                applicationForm.getSupervisorFeedback());
    }

    // Returns a lightweight DTO
    public ApplicationFormDTO_Lightweight mapEntityToSmallerDTO(ApplicationForm applicationForm) {
        return new ApplicationFormDTO_Lightweight(
                applicationForm.getFirstName(),
                applicationForm.getLastName(),
                applicationForm.getMatriculationNumber(),
                applicationForm.getSemester(),
                applicationForm.getStatus()
        );
    }

    @Transactional
    public ApplicationFormDTO saveApplicationForm(ApplicationFormDTO applicationFormDTO, Long user_id){

        User user = userRepository.findById(user_id)
                .orElseThrow(() -> new IllegalArgumentException("Benutzer nicht gefunden"));

        if (applicationFormRepository.findByUserId(user_id).isPresent()) {
            throw new IllegalStateException("Ein aktueller Antrag existiert bereits.");
        }

        //Check, whether student is going to work at least 680 hrs during the internship before saving the applciation.
        if(requiredWorkingHrsFulfilled(applicationFormDTO)){
            ApplicationForm applicationForm = mapDTOToEntity(applicationFormDTO);
            applicationForm.setStatus(ApplicationStatus.RECEIVED);
            applicationForm.setUser(user);

            ApplicationForm savedApplicationForm = applicationFormRepository.save(applicationForm);
            return mapEntityToDTO(savedApplicationForm);
        }
        else{
            throw new IllegalStateException("Das Minimum von 680 Arbeitsstunden wird nicht erreicht.");
        }
    }

    @Transactional(readOnly = true)
    public ApplicationFormDTO getApplicationFormByUserId(Long user_id){
        Optional<ApplicationForm> applicationForm = applicationFormRepository.findByUserId(user_id);
        if (applicationForm.isEmpty()) {
            return null;
        }
        return mapEntityToDTO(applicationForm.orElse(null));
    }

    @Transactional
    public void deleteApplicationForm(ApplicationForm updatedApplicationForm) {
        updatedApplicationForm.setStatus(ApplicationStatus.DELETED);
    }

    /* Method allows supervisor to see all relevant applications.
    Relevant applications have either one of these statuses: received, flagged, declined.
    Overview included: name, matriculation no., status of application, semester.*/
    public List<ApplicationFormDTO_Lightweight> getOverviewOfAllApplicationForms(){
        List<ApplicationForm> applicationForms = applicationFormRepository.findAll();
        return applicationForms.stream()
                .filter(applicationForm -> applicationForm.getStatus() == ApplicationStatus.RECEIVED
                || applicationForm.getStatus() == ApplicationStatus.FLAGGED
                || applicationForm.getStatus() == ApplicationStatus.DECLINED)
                .map(this::mapEntityToSmallerDTO)
                .collect(Collectors.toList());
    }

    // Allow student to edit form after it was flagged
    public ApplicationFormDTO saveEditedApplicationForm(Long applicationId, ApplicationFormDTO applicationFormDTO) {
        // Check whether application exists
        if (applicationId == null) {
            throw new IllegalArgumentException("Antragsformular wurde nicht gefunden");
        }

        ApplicationForm applicationForm = mapDTOToEntity(applicationFormDTO);

        // Check whether application is flagged
        if (applicationFormRepository.findStatusByApplicationId(applicationId) == ApplicationStatus.FLAGGED) {
            // Status changes from 'FLAGGED'
            applicationForm.setStatus(ApplicationStatus.RECEIVED);
            // Updated form is saved
            applicationFormRepository.save(applicationForm);
        }
        return mapEntityToDTO(applicationForm);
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
        ApplicationForm applicationForm = applicationFormRepository.findById(formId)
                .orElseThrow(() -> new IllegalArgumentException("Antragsformular wurde nicht gefunden."));

        // Check if the application form belongs to the given user
        if (!applicationForm.getUser().getUserId().equals(userId)) {
            throw new IllegalStateException("Dieses Antragsformular ist nicht Eigentum des Nutzers");
        }

        // Return the status of the application form
        return applicationForm.getStatus().name();
    }

    // This method changes the application status to 'accepted' after the supervisor clicked on the
    // corresponding button in the frontend.
    public ApplicationFormDTO acceptApplication(Long userId) {
        ApplicationForm applicationForm = applicationFormRepository.findByUserID(userId);
        if (applicationForm.getStatus() == ApplicationStatus.ACCEPTED) {
            throw new IllegalArgumentException("Der Praktikumsantrag wurde bereits genehmigt.");
        }
        else if (applicationForm.getStatus() == ApplicationStatus.DECLINED) {
            throw new IllegalArgumentException("Der Praktikumsantrag wurde bereits abgelehnt.");
        }
        else if (applicationForm.getStatus() == ApplicationStatus.DELETED) {
            throw new IllegalArgumentException("Der Praktikumsantrag wurde von der antragsstellenden Person gelöscht und kann nicht mehr genehmigt werden.");
        }
        else if (applicationForm.getStatus() == ApplicationStatus.RECEIVED || applicationForm.getStatus() == ApplicationStatus.IN_PROGRESS) {
            applicationForm.setStatus(ApplicationStatus.ACCEPTED);
            return mapEntityToDTO(applicationForm);
        }
        throw new UnsupportedOperationException("Die Anfrage konnte nicht verarbeitet werden.");
    }

    // This method changes the application status to 'declined' after the supervisor clicked on the
    // corresponding button in the frontend. The supervisor's feedback is saved to the database.
    public ApplicationFormDTO rejectApplication(Long userId, ApplicationFormDTO applicationFormDTO) {
        ApplicationForm applicationForm = applicationFormRepository.findByUserID(userId);
        if (applicationForm.getStatus() == ApplicationStatus.ACCEPTED) {
            throw new IllegalArgumentException("Der Praktikumsantrag wurde bereits genehmigt.");
        }
        else if (applicationForm.getStatus() == ApplicationStatus.DECLINED) {
            throw new IllegalArgumentException("Der Praktikumsantrag wurde bereits abgelehnt.");
        }
        else if (applicationForm.getStatus() == ApplicationStatus.DELETED) {
            throw new IllegalArgumentException("Der Praktikumsantrag wurde von der antragsstellenden Person gelöscht und kann nicht mehr genehmigt werden.");
        }
        else if (applicationForm.getStatus() == ApplicationStatus.RECEIVED || applicationForm.getStatus() == ApplicationStatus.IN_PROGRESS) {
            applicationForm.setStatus(ApplicationStatus.DECLINED);
            // The supervisor's feedback is extracted from the DTO
            applicationForm.setSupervisorFeedback(applicationFormDTO.getSupervisorFeedback());
            /*
            FRAGE: Ist das ausreichend so? Muss ich das Form noch in der DB speichern?
             */
            return mapEntityToDTO(applicationForm);
        }
        throw new UnsupportedOperationException("Die Anfrage konnte nicht verarbeitet werden.");
    }

    public boolean requiredWorkingHrsFulfilled(ApplicationFormDTO applicationFormDTO) {
        double requiredWorkingHrsOfInternship = 680;
        double totalWorkedHrsDuringInternship;
        double hrsPerDay = applicationFormDTO.getHrsPerWeek()/5;

        // Arbeitstage (alle Tage minus Wochenenden und Feiertagen) mal Arbeitsstd./Tag
        totalWorkedHrsDuringInternship = allWorkingDaysInternship(applicationFormDTO) * hrsPerDay;

        return totalWorkedHrsDuringInternship >= requiredWorkingHrsOfInternship;
    }

    public double allWorkingDaysInternship(ApplicationFormDTO applicationFormDTO) {
        LocalDate beginningOfInternship = applicationFormDTO.getBeginningOfInternshipDate();
        LocalDate endOfInternship = applicationFormDTO.getEndOfInternshipDate();

        if(beginningOfInternship.isBefore(endOfInternship) && beginningOfInternship != null && endOfInternship != null) {
            // Determine which days are on the weekend to exclude them later.
            Predicate<LocalDate> isWeekend = date -> date.getDayOfWeek() == DayOfWeek.SATURDAY
                    || date.getDayOfWeek() == DayOfWeek.SUNDAY;

            // Get all holidays during internship.
            List<LocalDate> holidays = findAllHolidays(beginningOfInternship, endOfInternship);

            // Filter for all days that aren't weekends.
            List<LocalDate> businessDays = beginningOfInternship.datesUntil(endOfInternship)
                    .filter(isWeekend.negate())
                    .collect(Collectors.toList());

            // Exclude all holidays from the business days.
            businessDays.removeAll(holidays);

            return businessDays.size();
        }
        else {
            throw new IllegalArgumentException("Bitte überprüfe das Start- und Enddatum des Praktikums.");
        }
    }

    public List<LocalDate> findAllHolidays(LocalDate beginningOfInternship, LocalDate endOfInternship) {
        try{
            String apiUrl = "https://get.api-feiertage.de?states=be";
            String years = beginningOfInternship.getYear() == endOfInternship.getYear()
                    ? String.valueOf(beginningOfInternship.getYear())
                    : beginningOfInternship.getYear() + "," + endOfInternship.getYear();

            String result = webClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .path("/")
                            .queryParam("years", years) // Filter holidays according to year
                            .queryParam("states", "be") // Filter for holidays in Berlin
                            .build())
                    .retrieve()
                    .bodyToMono(String.class) // JSON-Antwort als String abrufen
                    .block();

            return parseHolidaysFromJson(response);
        } catch (Exception e) {
            throw new IllegalStateException("Fehler beim Abrufen der Feiertage: " + e.getMessage());
        }
    }

    private List<LocalDate> parseHolidaysFromJson(Response response) {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            List<String> holidays = objectMapper.readValue(jsonResponse, new TypeReference<>() {
            });
        } catch (Exception e) {
            throw new IllegalStateException("Fehler beim Parsen der Feiertage: " + e.getMessage());
        }
    }
}


