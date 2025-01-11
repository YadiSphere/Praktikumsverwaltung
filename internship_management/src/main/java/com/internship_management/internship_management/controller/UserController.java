package com.internship_management.internship_management.controller;


import com.internship_management.internship_management.dto.UserDTO;
import com.internship_management.internship_management.repositories.UserRepository;
import com.internship_management.internship_management.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

/* After new users complete the signup part in the frontend, the HTTP request as well as their information (email, password)
come into the backend through this controller layer for the user management.*/

@RestController
@RequestMapping("/users")
@CrossOrigin(origins = "http://localhost:8080")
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
    public ResponseEntity<?> createUser(@RequestBody UserDTO userDTO) throws IllegalAccessException {
        // Check whether user is already registered.
        if(userAlreadyExists(userDTO.getEmail())) {
            throw new IllegalStateException("User existiert  bereits. Bitte logge dich stattdessen ein, um auf deinen Account zuzugreifen.");
        }

        /* If the user's email address doesn't already exist in database, the new user will be assumed to be unregistered up until now and their information
        (email, password) will be saved to the database via the service layer by calling on that layer's saveUser() method and passing the DTO into it.*/
        UserDTO createdUserDTO = userService.saveUser(userDTO);

        // Ensure successful user creation
        if (createdUserDTO == null) {
            throw new IllegalStateException("Beim Erstellen des Accounts ist ein Fehler aufgetreten.");
        }

        // If user creation was successful: returning location header
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{user_id}")
                .buildAndExpand(createdUserDTO.getUserId())
                .toUri();
        //If the new user is added to the database, the backend informs the frontend by sending a CREATED HTTP response.
        return ResponseEntity.status(HttpStatus.CREATED).body(createdUserDTO);
    }

    // Check, whether the user already exists in the database by checking for duplicate email addresses before saving new user to the database.
    public boolean userAlreadyExists(String email) {
        return userRepository.findByEmail(email).isPresent();
    }

    // Method returns all existing users.
    @GetMapping
    public ResponseEntity<List<UserDTO>> getUsers() {
        List<UserDTO> users = userService.getAllUsers();
        if(users.isEmpty()){
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
        return ResponseEntity.status(HttpStatus.OK).body(users);
    }
}
