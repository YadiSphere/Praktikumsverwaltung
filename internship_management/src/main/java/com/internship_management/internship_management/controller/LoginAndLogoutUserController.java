package com.internship_management.internship_management.controller;

import com.internship_management.internship_management.dto.LoginRequestDTO;
import com.internship_management.internship_management.dto.LoginResponseDTO;
import com.internship_management.internship_management.services.LoginAndLogoutService;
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

                VaadinSession vaadinSession = VaadinSession.getCurrent();
                if(vaadinSession != null) {
                    vaadinSession.setAttribute("userId", loginResponse.getUserId());
                }

                return ResponseEntity.ok(loginResponse);
            } catch (IllegalArgumentException e) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
            }
        }

        /**
         * Gets the details of the currently logged-in user.
         *
         * @param session the HttpSession containing user session data.
         * @return the user's email if logged in.
         */
        @GetMapping("/currentUser")
        public ResponseEntity<?> getCurrentUser(HttpSession session) {
            String userEmail = (String) session.getAttribute("userEmail");

            if (userEmail == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
            }

            Map<String, String> response = new HashMap<>();
            response.put("email", userEmail);
            return ResponseEntity.ok(response);
        }

        /**
         * Gets the userId of the currently logged-in user.
         *
         * @param session the HttpSession containing user session data.
         * @return the user's ID if logged in.
         */
        @GetMapping("/currentUserId")
        public ResponseEntity<?> getCurrentUserId(HttpSession session) {
            Long userId = (Long) session.getAttribute("userId");

            if (userId == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
            }

            Map<String, Object> response = new HashMap<>();
            response.put("userId", userId);
            return ResponseEntity.ok(response);
        }

        /**
         * Logs out the user by clearing their session data.
         *
         * @param session the HttpSession to invalidate.
         * @return a status confirming the logout.
         */
        @PostMapping("/logout")
        public ResponseEntity<?> logoutUser(HttpSession session) {
            loginAndLogoutService.logout(session);
            return ResponseEntity.ok().build();
        }
    }
