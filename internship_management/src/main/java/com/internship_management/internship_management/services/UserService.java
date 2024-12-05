package com.internship_management.internship_management.services;

import com.internship_management.internship_management.entities.User;

import com.internship_management.internship_management.dto.UserDTO;
import com.internship_management.internship_management.repositories.UserRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/* This class represents the service layer of user management and handles the actual User entity objects. It is able to map a DTO to an entity and vice versa.
It's wired into the data access layer because it needs to be able to store new users in the database via UserRepository.*/

@Service
public class UserService {

    private UserRepository userRepository;

    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Convert User to User DTO.
    private UserDTO mapUserToDTO(User user){
        UserDTO userDTO = new UserDTO(user.getEmail(), user.getPassword());
        userDTO.setUser_id(user.getUser_id());
        userDTO.setUserRole(user.getRole());
        return userDTO;
    }

    // Convert User DTO to User.
    private User mapDtoToEntity(UserDTO userDTO){
        return new User(userDTO.getEmail(), userDTO.getPassword(), userDTO.getUserRole());
    }

    public List<UserDTO> getAllUsers() {
        return userRepository.findAll().stream()
                .map(this::mapUserToDTO)
                .collect(Collectors.toList());
    };

    // Method saves a user object to the database and returns a DTO object to the controller layer.
    // If the user's email already exists, the user can't be saved to the database again.
    public UserDTO saveUser(@Valid UserDTO userDTO) throws IllegalAccessException {
        if(userRepository.userAlreadyExistsByEmail(userDTO.getEmail())) {
            throw new IllegalAccessException("User existiert bereits. Bitte logge dich stattdessen ein, um auf deinen Account zuzugreifen.");
        }
        User user = mapDtoToEntity(userDTO);
        User savedUser = userRepository.save(user);
        return mapUserToDTO(savedUser);
    }
}

