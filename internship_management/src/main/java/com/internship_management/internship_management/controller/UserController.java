package com.internship_management.internship_management.controller;


import com.internship_management.internship_management.dto.UserDTO;
import com.internship_management.internship_management.repositories.UserRepository;
import com.internship_management.internship_management.services.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

/* After new users complete the signup part in the frontend, the HTTP request as well as their information (email, password) come into the backend
through this controller layer for the user management.*/

@RestController
public class UserController {

    private final UserRepository userRepository;
    private UserService userService;

    /* This method handles HTTP POST requests for http://example.com/registration. To save new users, POST requests for path /registration is called on.
    The request's content gets automatically tranformed into a UserDTO object. This object is handed over to the JpaRepository and saved to the database table
    where we store the users.*/
    @PostMapping("/registration")
    public ResponseEntity<?> createUser(@Valid @RequestBody UserDTO userDTO) throws IllegalAccessException {
        /* If the user's email address doesn't already exist in database, the new user will be assumed to be unregistered up until now and their information
        (email, password) will be saved to the database via the service layer by calling on that layer's saveUser() method and passing the DTO into it.*/
        if(!userAlreadyExists(userDTO.getEmail())) {
            UserDTO createdUserDTO = userService.saveUser(userDTO);
            URI location = ServletUriComponentsBuilder
                    .fromCurrentRequest()
                    .path("/{user_id}")
                    .buildAndExpand(createdUserDTO.getId())
                    .toUri();
            //If the new user is added to the database, the backend informs the frontend by sending a CREATED HTTP response.
            return ResponseEntity.status(HttpStatus.CREATED).body(createdUserDTO);
        }
        //Otherwise, it sends a CONFLICT response.
        else {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("User existiert  bereits. Bitte logge dich stattdessen ein, um auf deinen Account zuzugreifen.");
        }
    }

    // Check, whether the user already exists in the database by checking for duplicate email addresses before saving new user to the database.*/
    public boolean userAlreadyExists(String email) {
        return userRepository.findByEmail(email).isPresent();
    }

    @Autowired
    public UserController(UserService userService, UserRepository userRepository) {
        this.userService = userService;
        this.userRepository = userRepository;
    }

    // Method returns the existing users.
    @GetMapping
    public ResponseEntity<List<UserDTO>> getUsers() {
        List<UserDTO> users = userService.getAllUsers();
        if(users.isEmpty()){
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
        return ResponseEntity.status(HttpStatus.OK).body(users);
    }
}


