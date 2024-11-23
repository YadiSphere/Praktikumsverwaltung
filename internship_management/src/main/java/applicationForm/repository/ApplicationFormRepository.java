package applicationForm.repository;

import applicationForm.entity.ApplicationForm;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public class ApplicationFormRepository {
    public interface UserRepository extends JpaRepository<ApplicationForm, Long> {
    }
}
