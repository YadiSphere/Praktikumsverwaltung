package com.internship_management.internship_management.services;

import com.internship_management.internship_management.dto.LoginRequestDTO;
import com.internship_management.internship_management.dto.LoginResponseDTO;
import com.internship_management.internship_management.entities.User;
import com.internship_management.internship_management.enums.UserRole;
import com.internship_management.internship_management.repositories.UserRepository;
import jakarta.servlet.http.HttpSession;

import java.util.Optional;

public class LoginAndLogoutService {

    private UserRepository userRepository;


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
