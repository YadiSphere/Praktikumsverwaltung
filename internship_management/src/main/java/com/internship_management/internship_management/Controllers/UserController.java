package com.internship_management.internship_management.Controllers;

import com.internship_management.internship_management.Entities.User;
import com.internship_management.internship_management.Repositories.UserRepository;
import com.internship_management.internship_management.Services.UserService;
import com.internship_management.internship_management.dto.UserDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

// Method handles HTTP POST requests for http://example.com/registration

@RestController
public class UserController {

    private final UserRepository userRepository;
    private UserService userService;
    /*
    Von hier: https://spring.io/guides/tutorials/rest
     */
    /*
    To save new users, POST requests for path /registration is called on.
    The request's content gets automatically tranformed into a User object.
    This object is handed over to the JpaRepository and saved to the database.
     */

    @PostMapping("/registration")   // ist POST here richtig, oder wäre das PUT?
    public ResponseEntity<UserDTO> createUser(@RequestBody UserDTO userDTO){
        UserDTO createdUser = userService.saveUser(userDTO);
        return ResponseEntity.ok(createdUser);
    }

    /*
    SOLL ICH auch Get & Delete implementieren? Get wird erst für Login nötig.
    Delete brauchen wir nicht, weil es für Konten keine Löschfunktion gibt laut unserer US.
     */

    @Autowired
    public UserController(UserService userService, UserRepository userRepository) {
        this.userService = userService;
        this.userRepository = userRepository;
    }

    @GetMapping
    public List<UserDTO> getUsers() {return userService.getALLAppUsers();}

}
