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

/* After new users complete the signup part in the frontend, the HTTP request as well as their information (email, password)
come into the backend through this controller layer for the user management.*/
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

    /* This method is the endpoint for user registration. To save new users, POST request for path /registration is called on.
    The request's content gets automatically tranformed into a UserDTO object. This object is handed over to the JpaRepository and saved to the database table
    where we store the users.*/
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

    // Check, whether the user already exists in the database by checking for duplicate email addresses before saving new user to the database.
    public boolean userAlreadyExists(String email) {
        return userRepository.findByEmail(email).isPresent();
    }
}