package com.internship_management.internship_management.controller;

import com.internship_management.internship_management.dto.LoginRequestDTO;
import com.internship_management.internship_management.dto.LoginResponseDTO;
import com.internship_management.internship_management.services.LoginService;
import com.vaadin.flow.server.VaadinSession;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class LoginController {

    private final LoginService loginService;

        @Autowired
        public LoginController(LoginService loginAndLogoutService) {
            this.loginService = loginAndLogoutService;
        }

        /**
         * Handles login requests.
         * Returns user details in a structured DTO if login is successful.
         *
         * @param loginRequestDTO contains the user's email and password.
         * @return a LoginResponseDTO with user details or an error message if login fails.
         */
        @PostMapping("/login")
        public ResponseEntity<?> loginUser(@RequestBody LoginRequestDTO loginRequestDTO, HttpSession httpSession) {
            try {
                LoginResponseDTO loginResponse = loginService.login(loginRequestDTO,httpSession);

                VaadinSession vaadinSession = VaadinSession.getCurrent();
                if(vaadinSession != null) {
                    vaadinSession.setAttribute("userId", loginResponse.getUserId());
                }

                return ResponseEntity.ok(loginResponse);
            } catch (IllegalArgumentException e) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
            }
        }


    }
