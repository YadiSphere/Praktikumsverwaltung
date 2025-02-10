package com.internship_management.internship_management.controller;

import com.internship_management.internship_management.dto.UserDTO;
import com.internship_management.internship_management.repositories.UserRepository;
import com.internship_management.internship_management.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST Controller for user management.
 * <p>
 * Handles user registration and checks for existing accounts.
 * </p>
 */
@RestController
@RequestMapping("/users")
public class UserController {

    private final UserRepository userRepository;
    private final UserService userService;

    @Autowired
    public UserController(UserService userService, UserRepository userRepository) {
        this.userService = userService;
        this.userRepository = userRepository;
    }

    /**
     * Registers a new user.
     *
     * @param userDTO The user details.
     * @return ResponseEntity with created user or error message.
     */
    @PostMapping("/registration")
    public ResponseEntity<?> createUser(@RequestBody UserDTO userDTO) {
        // Check whether user is already registered.
        if (userAlreadyExists(userDTO.getEmail())) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("E-Mail existiert bereits.");
        }

        UserDTO createdUserDTO = userService.saveUser(userDTO);

        // Ensure successful user creation
        if (createdUserDTO == null) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error");
        } else {
            // If the new user is added to the database, the backend informs the frontend by sending a CREATED HTTP response.
            return ResponseEntity.status(HttpStatus.CREATED).body(createdUserDTO);
        }
    }

    /**
     * Checks if a user with the given email already exists.
     *
     * @param email The user's email address.
     * @return {@code true} if user exists, otherwise {@code false}.
     */
    public boolean userAlreadyExists(String email) {
        return userRepository.findByEmail(email).isPresent();
    }
}