package com.internship_management.internship_management.services;

import com.internship_management.internship_management.dto.LoginRequestDTO;
import com.internship_management.internship_management.dto.LoginResponseDTO;
import com.internship_management.internship_management.entities.User;
import com.internship_management.internship_management.enums.UserRole;
import com.internship_management.internship_management.repositories.UserRepository;
import com.vaadin.flow.server.VaadinSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class LoginAndLogoutService {

    private final UserRepository userRepository;

    @Autowired
    public LoginAndLogoutService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * Handles user login.
     * Checks email and password, and saves session data.
     *
     * @param loginRequestDTO contains the user's email, password an ID.
     * @return a LoginResponseDTO with user details.
     */
    public LoginResponseDTO login(LoginRequestDTO loginRequestDTO) {
        User user = authenticateUser(loginRequestDTO);
        UserRole role = user.getRole();

        //Saving userId and e-mail in the VaadinSession
        VaadinSession.getCurrent().setAttribute("userId", user.getUserId());
        VaadinSession.getCurrent().setAttribute("role", user.getRole());

        //Return necessary data only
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
     * Logs out the user by closing the VaadinSession.
     *
     */
    public void logout() {
        VaadinSession.getCurrent().close();
    }
}
