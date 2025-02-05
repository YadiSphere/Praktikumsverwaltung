package com.internship_management.internship_management;


import com.internship_management.internship_management.dto.UserDTO;
import com.internship_management.internship_management.entities.User;
import com.internship_management.internship_management.enums.UserRole;
import com.internship_management.internship_management.repositories.UserRepository;
import com.internship_management.internship_management.services.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@ExtendWith(MockitoExtension.class)
public class UserServiceTests {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    private User testUser;
    private UserDTO testUserDTO;


    @BeforeEach
    public void setUp() {
        //student
        testUser = new User();
        testUser.setUserId(1L);
        testUser.setEmail("sophia@student.htw-berlin.de");
        testUser.setPassword("arli");
        testUser.setRole(UserRole.STUDENT);


        //DTO

        testUserDTO = new UserDTO("sophia@student.htw-berlin.de", "arli");
        testUserDTO.setUserId(1L);
    }

    @Test
    void testMapsUserToDTO() {
        testUser.setRole(UserRole.STUDENT);

        UserDTO dto = userService.mapUserToDTO(testUser);

        assertThat(dto).isNotNull();
        assertThat(dto.getEmail()).isEqualTo("sophia@student.htw-berlin.de");
        assertThat(dto.getUserRole()).isEqualTo(UserRole.STUDENT);
    }
    }






