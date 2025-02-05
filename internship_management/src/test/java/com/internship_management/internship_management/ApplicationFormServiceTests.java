package com.internship_management.internship_management;
import com.internship_management.internship_management.dto.ApplicationFormDTO;
import com.internship_management.internship_management.entities.ApplicationForm;
import com.internship_management.internship_management.entities.User;
import com.internship_management.internship_management.enums.ApplicationStatus;
import com.internship_management.internship_management.repositories.ApplicationFormRepository;
import com.internship_management.internship_management.repositories.UserRepository;
import com.internship_management.internship_management.services.ApplicationFormService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ApplicationFormServiceTests {

    @Mock
    private ApplicationFormRepository applicationFormRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private ApplicationFormService applicationFormService;

    private User testUser;
    private ApplicationForm testApplicationForm;
    private ApplicationFormDTO testApplicationFormDTO;

    @BeforeEach
    void setUp() {
        testUser = new User();
        testUser.setUserId(1L);

        testApplicationForm = new ApplicationForm();
        testApplicationForm.setApplicationId(2L);
        testApplicationForm.setUser(testUser);
        testApplicationForm.setStatus(ApplicationStatus.RECEIVED);

        testApplicationFormDTO = new ApplicationFormDTO();
        testApplicationFormDTO.setFirstName("Yadigar");

    }

    @Test
    void testSaveApplicationForm_Success() {
        // Mock User
        when(userRepository.findById(1L)).thenReturn(Optional.of(testUser));

        // Mock ApplicationForm
        testApplicationForm.setFirstName("Yadigar");
        when(applicationFormRepository.save(any(ApplicationForm.class))).thenReturn(testApplicationForm);

        // Execute
        ApplicationFormDTO result = applicationFormService.saveApplicationForm(testApplicationFormDTO, 1L);

        // Assert
        assertThat(result).isNotNull();
        assertThat(result.getFirstName()).isEqualTo("Yadigar");

    }

    @Test
    void testSaveApplicationForm_UserNotFound() {
        when(userRepository.findById(2L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> applicationFormService.saveApplicationForm(testApplicationFormDTO, 2L))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("User nicht gefunden.");
    }


    @Test
    void testUserHasActiveApplication_False_UserNotFound() {
        when(userRepository.findById(2L)).thenReturn(Optional.empty());

        boolean result = applicationFormService.userHasActiveApplication(2L);
        assertThat(result).isFalse();
    }

    @Test
    void testMapEntityToDTO() {

        ApplicationForm applicationForm = new ApplicationForm();
        applicationForm.setApplicationId(1L);
        applicationForm.setFirstName("Yadigar");

        ApplicationFormDTO dto = applicationFormService.mapEntityToDTO(applicationForm);


        assertThat(dto).isNotNull();
        assertThat(dto.getFirstName()).isEqualTo("Yadigar");

    }


    @Test
    void testGetApplicationFormByApplicationId_NotFound() {
        when(applicationFormRepository.findById(2L)).thenReturn(Optional.empty());

        ApplicationFormDTO result = applicationFormService.getApplicationFormByApplicationId(2L);
        assertThat(result).isNull();
    }

    @Test
    void testFlagApplicationForm_Success() {

        testApplicationForm.setStatus(ApplicationStatus.RECEIVED);


        when(applicationFormRepository.findById(2L)).thenReturn(Optional.of(testApplicationForm));
        when(applicationFormRepository.save(any(ApplicationForm.class))).thenReturn(testApplicationForm);


        ApplicationForm result = applicationFormService.flagApplicationForm(2L, "Fehlende Unterlagen");


        assertThat(result).isNotNull();
        assertThat(result.getStatus()).isEqualTo(ApplicationStatus.FLAGGED);
        assertThat(result.getComments()).isEqualTo("Fehlende Unterlagen");
    }


    @Test
    void testFlagApplicationForm_AlreadyAccepted() {

        testApplicationForm.setStatus(ApplicationStatus.ACCEPTED);


        when(applicationFormRepository.findById(2L)).thenReturn(Optional.of(testApplicationForm));

        assertThatThrownBy(() -> applicationFormService.flagApplicationForm(2L, "Fehlende Unterlagen"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Der Antrag kann nicht bemängelt werden, weil er sich bereits in genehmigtem Zustand befindet.");
    }
    @Test
    void testFlagApplicationForm_NotFound() {
        when(applicationFormRepository.findById(2L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> applicationFormService.flagApplicationForm(2L, "Fehlende Unterlagen"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Antragsformular nicht gefunden.");
    }




    @Test
    void testRejectApplication_Success() {
        testApplicationForm.setStatus(ApplicationStatus.RECEIVED);
        applicationFormService.rejectApplication(testApplicationForm);

        assertThat(testApplicationForm.getStatus()).isEqualTo(ApplicationStatus.DECLINED);
    }

    }