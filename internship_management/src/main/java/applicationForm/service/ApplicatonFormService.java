package applicationForm.service;

import applicationForm.repository.ApplicationFormRepository;
import applicationForm.enums.SemesterType;
import applicationForm.entity.ApplicationForm;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ApplicatonFormService {

    private final ApplicationFormRepository applicationFormRepository;

    @Autowired
    public ApplicatonFormService(ApplicationFormRepository applicationFormRepository) {
        this.applicationFormRepository = applicationFormRepository;
    }

    @Transactional
    public List<ApplicationForm> getApplicatonForms() {
        return List.of(
                new ApplicationForm(
                        "Max Mustermann",
                        "123456",
                        LocalDate.of(1995, 5, 20),
                        "Musterstraße 1",
                        "12345",
                        "Musterstadt",
                        "+49123456789",
                        "max.mustermann@example.com",
                        "Frau Schmidt",
                        6,
                        SemesterType.WINTER,
                        "Softwareentwicklung",
                        false,
                        "Mathematik",
                        true,
                        "Tech Solutions GmbH",
                        "Firmenstraße 10",
                        "54321",
                        "Firmenstadt",
                        "Herr Becker",
                        "+49876543210",
                        "kontakt@techsolutions.de",
                        LocalDate.of(2024, 6, 1),
                        LocalDate.of(2024, 12, 31),
                        "Entwicklung",
                        "Entwicklung von Webanwendungen"
                )
        );
    }
}
