package com.internship_management.internship_management.services;

import com.internship_management.internship_management.dto.LoginRequestDTO;
import com.internship_management.internship_management.dto.LoginResponseDTO;
import com.internship_management.internship_management.entities.User;
import com.internship_management.internship_management.enums.UserRole;
import com.internship_management.internship_management.repositories.UserRepository;


import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * This class represents the service layer for user authentication.
 * <p>
 * It handles login functionality by verifying user credentials and managing session data.
 * It also maps between DTOs and entity objects and interacts with the database via {@link UserRepository}.
 * </p>
 */
@Service
public class LoginService {

    private final UserRepository userRepository;

    /**
     * Constructs the {@code LoginService} with a {@code UserRepository}.
     *
     * @param userRepository The repository for user data access.
     */
    @Autowired
    public LoginService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * Handles user login by verifying credentials and storing session data.
     *
     * @param loginRequestDTO Contains the user's email and password.
     * @param session The {@link HttpSession} object to store session data.
     * @return A {@link LoginResponseDTO} containing authenticated user details.
     * @throws IllegalArgumentException If authentication fails.
     */
    public LoginResponseDTO login(LoginRequestDTO loginRequestDTO, HttpSession session) {
        User user = authenticateUser(loginRequestDTO);
        UserRole role = user.getRole();

        // Store user ID and email in the session
        session.setAttribute("userId", user.getUserId());
        session.setAttribute("userEmail", user.getEmail());

        // Return only necessary data
        return new LoginResponseDTO(user.getEmail(), role.name(), user.getUserId());
    }

    /**
     * Authenticates a user by checking the provided email and password.
     *
     * @param loginRequestDTO Contains the user's email and password.
     * @return The authenticated {@link User} object.
     * @throws IllegalArgumentException If the login fails due to incorrect credentials or non-existing user.
     */
    public User authenticateUser(LoginRequestDTO loginRequestDTO) {
        Optional<User> userOptional = userRepository.findByEmail(loginRequestDTO.getEmail());

        if (userOptional.isPresent()) {
            User user = userOptional.get();

            // Verify password
            if (!user.getPassword().equals(loginRequestDTO.getPassword())) {
                throw new IllegalArgumentException("Ungültiges Passwort.");
            }
            return user;
        } else {
            throw new IllegalArgumentException("Benutzer existiert nicht.");
        }
    }
}
