package com.internship_management.internship_management.Controllers;


import com.internship_management.internship_management.Services.UserService;
import com.internship_management.internship_management.dto.LoginRequestDTO;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
    @RequestMapping("/api/auth")
    public class LoginUserController {

        private final UserService userService;

        @Autowired
        public LoginUserController(UserService userService) {
            this.userService = userService;
        }

        /**
         * Handles login requests.
         * Checks the user's email and password, assigns a role, and returns a success message.
         *
         * @param loginRequestDTO contains the user's email and password.
         * @param session the HttpSession object to store session data.
         * @return a success message with the assigned role.
         */
        @PostMapping("/login")
        public ResponseEntity<?> loginUser(@RequestBody LoginRequestDTO loginRequestDTO, HttpSession session) {
            String message = userService.login(loginRequestDTO, session);
            String role = (String) session.getAttribute("userRole");
            return ResponseEntity.ok(message + " Rolle zugewiesen: " + role);
        }

        /**
         * Gets the details of the currently logged-in user.
         *
         * @param session the HttpSession containing user session data.
         * @return the user's email and role if logged in.
         */
        @GetMapping("/currentUser")
        public ResponseEntity<?> getCurrentUser(HttpSession session) {
            String userEmail = (String) session.getAttribute("userEmail");
            String userRole = (String) session.getAttribute("userRole");

            if (userEmail == null || userRole == null) {
                return ResponseEntity.status(401).body("Kein Benutzer ist eingeloggt.");
            }
            return ResponseEntity.ok("Eingeloggt als: " + userEmail + ", Rolle: " + userRole);
        }

        /**
         * Logs out the user by clearing their session data.

         * @param session the HttpSession to invalidate.
         * @return a message confirming the logout.
         */
        @PostMapping("/logout")
        public ResponseEntity<?> logoutUser(HttpSession session) {
            userService.logout(session);
            return ResponseEntity.ok("Abmeldung erfolgreich. Sitzung beendet.");
        }

    }
