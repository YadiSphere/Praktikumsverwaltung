package com.internship_management.internship_management.Controllers;

import com.internship_management.internship_management.Entities.User;
import com.internship_management.internship_management.Repositories.UserRepository;
import com.internship_management.internship_management.Services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

// Method handles HTTP POST requests for http://example.com/registration

@RestController
@PostMapping("/registration")
public class UserController {

    private final UserRepository userRepository;

    /*
    Von hier: https://spring.io/guides/tutorials/rest
     */
    User newUser(@RequestBody User newUser){
        return userRepository.save(newUser);
    }

    private UserService userService;

    @Autowired
    public UserController(UserService userService, UserRepository userRepository) {
        this.userService = userService;
        this.userRepository = userRepository;
    }

    @GetMapping
    public List<User> getUsers() {return userService.getAppUsers();}

}
