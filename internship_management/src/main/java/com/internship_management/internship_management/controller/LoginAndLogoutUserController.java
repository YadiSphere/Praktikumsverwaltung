package com.internship_management.internship_management.controller;

import com.internship_management.internship_management.dto.LoginRequestDTO;
import com.internship_management.internship_management.dto.LoginResponseDTO;
import com.internship_management.internship_management.services.LoginAndLogoutService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class LoginAndLogoutUserController {

    private final LoginAndLogoutService loginAndLogoutService;

    @Autowired
    public LoginAndLogoutUserController(LoginAndLogoutService loginAndLogoutService) {
        this.loginAndLogoutService = loginAndLogoutService;
    }

    /**
     * Handles login requests.
     * Returns user details in a structured DTO if login is successful.
     *
     * @param loginRequestDTO contains the user's email and password.
     * @param session the HttpSession object to store session data.
     * @return a LoginResponseDTO with user details or an error message if login fails.
     */
    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody LoginRequestDTO loginRequestDTO, HttpSession session) {
        try {
            LoginResponseDTO loginResponse = loginAndLogoutService.login(loginRequestDTO, session);
            return ResponseEntity.ok(loginResponse);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }


}