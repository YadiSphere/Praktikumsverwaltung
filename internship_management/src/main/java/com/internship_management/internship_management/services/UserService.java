package com.internship_management.internship_management.services;


import com.internship_management.internship_management.entities.User;

import com.internship_management.internship_management.dto.UserDTO;
import com.internship_management.internship_management.enums.UserRole;
import com.internship_management.internship_management.repositories.UserRepository;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

import java.util.stream.Collectors;

/**
 * Service layer for user management.
 * <p>
 * Handles user entity operations such as mapping between DTOs and entities,
 * saving new users, and assigning user roles based on email addresses.
 * </p>
 * <p>
 * This service interacts with the data access layer to persist users via {@link UserRepository}.
 * </p>
 */
@Service
public class UserService {

    private final UserRepository userRepository;

    /**
     * Constructs the {@code UserService} with a {@code UserRepository}.
     *
     * @param userRepository Repository for user data access.
     */
    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * Converts a {@link User} entity to a {@link UserDTO}.
     *
     * @param user The entity containing user data.
     * @return A DTO representation of the user.
     */
    public UserDTO mapUserToDTO(User user) {
        UserDTO userDTO = new UserDTO(user.getEmail(), user.getPassword());
        userDTO.setUserId(user.getUserId());
        userDTO.setUserRole(user.getRole());
        return userDTO;
    }

    /**
     * Converts a {@link UserDTO} to a {@link User} entity.
     *
     * @param userDTO The DTO containing user data.
     * @return A mapped User entity.
     */
    private User mapDtoToEntity(UserDTO userDTO) {
        return new User(userDTO.getEmail(), userDTO.getPassword(), userDTO.getUserRole());
    }

    /**
     * Retrieves all users and returns them as a list of {@link UserDTO}.
     *
     * @return A list of user DTOs.
     */
    public List<UserDTO> getAllUsers() {
        return userRepository.findAll().stream()
                .map(this::mapUserToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Saves a new user to the database and returns a DTO.
     * <p>
     * - If the user's email already exists, they cannot be saved again. <br>
     * - The user's role is determined based on their email address.
     * </p>
     *
     * @param userDTO The user data to be saved.
     * @return The saved user as a DTO.
     */
    public UserDTO saveUser(@Valid UserDTO userDTO) {
        UserRole userRole = determineUserRole(userDTO.getEmail());

        // Map DTO to entity
        User user = mapDtoToEntity(userDTO);
        user.setRole(userRole);

        // Save user to database
        return mapUserToDTO(userRepository.save(user));
    }

    /**
     * Assigns a role based on the user's email address.
     * <p>
     * - Emails containing "student.htw-berlin" are assigned the STUDENT role. <br>
     * - Emails with "@htw-berlin" (excluding "student") are assigned the SUPERVISOR role.
     * </p>
     *
     * @param email The user's email address.
     * @return The assigned {@link UserRole}.
     * @throws IllegalArgumentException If the email does not match the expected pattern.
     */
    private UserRole determineUserRole(String email) {
        if (email.contains("student.htw-berlin")) {
            return UserRole.STUDENT;
        } else if (email.contains("@htw-berlin")) {
            return UserRole.SUPERVISOR;
        } else {
            throw new IllegalArgumentException("Bitte gib eine gültige HTW-Mailadresse an.");
        }
    }
}

