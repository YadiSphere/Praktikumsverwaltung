package com.internship_management.internship_management.services;

import com.internship_management.internship_management.dto.LoginRequestDTO;
import com.internship_management.internship_management.dto.LoginResponseDTO;
import com.internship_management.internship_management.entities.User;

import com.internship_management.internship_management.dto.UserDTO;
import com.internship_management.internship_management.enums.UserRole;
import com.internship_management.internship_management.repositories.UserRepository;
import jakarta.servlet.http.HttpSession;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/* This class represents the service layer of user management and handles the actual User entity objects. It is able to map a DTO to an entity and vice versa.
It's wired into the data access layer because it needs to be able to store new users in the database via UserRepository.*/

@Service

public class UserService {

    private final UserRepository userRepository;

    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Convert User to User DTO.
    public UserDTO mapUserToDTO(User user){
        UserDTO userDTO = new UserDTO(user.getEmail(), user.getPassword());
        userDTO.setUserId(user.getUserId());
        userDTO.setUserRole(user.getRole());
        return userDTO;
    }

    // Convert User DTO to User.
    private User mapDtoToEntity(UserDTO userDTO){
        return new User(userDTO.getEmail(), userDTO.getPassword(), userDTO.getUserRole());
    }

    public List<UserDTO> getAllUsers() {
        return userRepository.findAll().stream()
                .map(this::mapUserToDTO)
                .collect(Collectors.toList());
    };

    // Method saves a user object to the database and returns a DTO object to the controller layer.
    // If the user's email already exists, the user can't be saved to the database again.
    public UserDTO saveUser(@Valid UserDTO userDTO) {
        UserRole userRole = determineUserRole(userDTO.getEmail());

        // Map DTO to entity User
        User user = mapDtoToEntity(userDTO);
        user.setRole(userRole);

        // Save user to database
        return mapUserToDTO(userRepository.save(user));
    }

    /**
     * Assigns a role based on the user's email address.
     *
     * - Emails with "student.htw-berlin" get the STUDENT role.
     * - Emails with "@htw-berlin" (but not "student") get the SUPERVISOR role.
     *
     * @param email the user's email address.
     * @return the assigned UserRole.
     * @throws IllegalArgumentException if the email does not match the expected pattern.
     */
    private UserRole determineUserRole(String email) {
        if (email.contains("student.htw-berlin")) {
            return UserRole.STUDENT;
        } else if (email.contains("@htw-berlin")) {
            return UserRole.SUPERVISOR;
        } else {
            throw new IllegalArgumentException("Bitte gib eine gültige HTW-Mailadresse an.");
        }
    }


    /** /**
     * Handles user login.
     * Checks email and password, and saves session data.
     *
     * @param loginRequestDTO contains the user's email and password.
     * @param session the HttpSession object to store session data.
     * @return a LoginResponseDTO with user details.
     */
    public LoginResponseDTO login(LoginRequestDTO loginRequestDTO, HttpSession session) {
        User user = authenticateUser(loginRequestDTO);
        UserRole role = determineUserRole(user.getEmail());
        createSession(session, user.getEmail());

        // Rückgabe nur der notwendigen Daten
        return new LoginResponseDTO(user.getEmail(), role.name());
    }

    /**
     * Checks if the user's email and password are correct.
     *
     * @param loginRequestDTO contains the user's email and password.
     * @return the authenticated User.
     * @throws IllegalArgumentException if login fails.
     */
    public User authenticateUser(LoginRequestDTO loginRequestDTO) {
        Optional<User> userOptional = userRepository.findByEmail(loginRequestDTO.getEmail());

        if (userOptional.isPresent()) {
            User user = userOptional.get();

            // Check if the password is correct
            if (!user.getPassword().equals(loginRequestDTO.getPassword())) {
                throw new IllegalArgumentException("Ungültiges Passwort.");
            }
            return user;
        } else {
            throw new IllegalArgumentException("Benutzer existiert nicht.");
        }
    }

    /**
     * Assigns a role based on the user's email address.
     *
     * @param email the user's email address.
     * @return the assigned UserRole.
     * @throws IllegalArgumentException if the email does not match the expected pattern.
     */
    private UserRole determineUserRole(String email) {
        if (email.contains("student.htw-berlin")) {
            return UserRole.STUDENT;
        } else if (email.contains("@htw-berlin")) {
            return UserRole.SUPERVISOR;
        } else {
            throw new IllegalArgumentException("Bitte gib eine gültige HTW-Mailadresse an.");
        }
    }

    /**
     * Saves the user's email in the session.
     *
     * @param session the HttpSession object.
     * @param email the user's email address.
     */
    public void createSession(HttpSession session, String email) {
        session.setAttribute("userEmail", email);
    }

    /**
     * Logs out the user by invalidating their session.
     *
     * @param session the HttpSession object to invalidate.
     */
    public void logout(HttpSession session) {
        if (session != null) {
            session.invalidate();
        }
    }
}