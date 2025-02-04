package com.internship_management.internship_management;

import com.internship_management.internship_management.entities.ApplicationForm;
import com.internship_management.internship_management.repositories.ApplicationFormRepository;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.Assert.*;

@SpringBootTest
public class ApplicationFormRepositoryTest {

    @Autowired
    private ApplicationFormRepository applicationFormRepository;

    @Test
    public void testFindByUser_UserId() {
        Long userId = 1L;

        List<ApplicationForm> applicationForms = applicationFormRepository.findByUser_UserId(userId);

        assertNotNull(applicationForms);
        assertFalse(applicationForms.isEmpty());
        assertEquals(3, applicationForms.size());
    }
}
