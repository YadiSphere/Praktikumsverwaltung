package com.internship_management.internship_management.Controllers;

import com.internship_management.internship_management.Repositories.UserRepository;
import com.internship_management.internship_management.Services.UserService;
import com.internship_management.internship_management.dto.UserDTO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;

// Method handles HTTP POST requests for http://example.com/registration

@RestController
public class UserController {

    private final UserRepository userRepository;
    private UserService userService;

    /*
    To save new users, POST requests for path /registration is called on.
    The request's content gets automatically tranformed into a User object.
    This object is handed over to the JpaRepository and saved to the database.
     */
    @PostMapping("/registration")
    public ResponseEntity<?> createUser(@Valid @RequestBody UserDTO userDTO){
        // If email address doesn't already exist in database, the new user will be assumed to be unregistered
        // until now and is added
        if(userAlreadyExists(userDTO.getEmail()) == false) {
            UserDTO createdUser = userService.saveUser(userDTO);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdUser);
        }
        else {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("User existiert  bereits. Bitte logge dich stattdessen ein, um auf deinen Account zuzugreifen.");
        }
    }

    // Check, whether the user already exists in the database by checking for duplicate
    // email addresses before saving new user to the database
    public boolean userAlreadyExists(String email) {
        /* MIT KORREKTEN Werten/Bezeichnungen passend zur DB anpassen
        ––> Members, email
        CODE ROT, weil noch keine Verbindung zur DB */

        return userRepository.findByEmail(email).isPresent();
    }

    @Autowired
    public UserController(UserService userService, UserRepository userRepository) {
        this.userService = userService;
        this.userRepository = userRepository;
    }

    // Method checks whether the users exist and then returns them
    @GetMapping
    public ResponseEntity<List<UserDTO>> getUsers() {
        List<UserDTO> users = userService.getAllAppUsers();
        if(users.isEmpty()){
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
        return ResponseEntity.status(HttpStatus.OK).body(users);
    }
}
