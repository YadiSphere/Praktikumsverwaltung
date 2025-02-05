package com.internship_management.internship_management.services;

import com.internship_management.internship_management.dto.LoginRequestDTO;
import com.internship_management.internship_management.dto.LoginResponseDTO;
import com.internship_management.internship_management.dto.UserDTO;
import com.internship_management.internship_management.entities.User;
import com.internship_management.internship_management.enums.UserRole;
import com.internship_management.internship_management.repositories.UserRepository;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/* This class represents the service layer of user management and handles the actual User entity objects. It is able to map a DTO to an entity and vice versa.
It's wired into the data access layer because it needs to be able to store new users in the database via UserRepository.*/
@Service

public class LoginAndLogoutService {

    private final UserRepository userRepository;

    @Autowired
    public LoginAndLogoutService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    /*
     * Handles user login.
     * Checks email and password, and saves session data.
     *
     * @param loginRequestDTO contains the user's email and password.
     * @param session the HttpSession object to store session data.
     * @return a LoginResponseDTO with user details.
     */
    public LoginResponseDTO login(LoginRequestDTO loginRequestDTO, HttpSession session) {
        User user = authenticateUser(loginRequestDTO);
        UserRole role = user.getRole();

        // Speichere die User-ID und E-Mail in der Session
        session.setAttribute("userId", user.getUserId());
        session.setAttribute("userEmail", user.getEmail());

        // Rückgabe nur der notwendigen Daten
        return new LoginResponseDTO(user.getEmail(), role.name(), user.getUserId());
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

}