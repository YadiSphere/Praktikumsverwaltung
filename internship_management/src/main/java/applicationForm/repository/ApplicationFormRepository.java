package applicationForm.repository;

import applicationForm.entity.ApplicationForm;
import com.internship_management.internship_management.Entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;



@Repository
public interface ApplicationFormRepository extends JpaRepository<ApplicationForm, Long> {

    Optional<ApplicationForm> findByUser(User user);

    Optional<ApplicationForm> findByUserId(Long userId);

}
