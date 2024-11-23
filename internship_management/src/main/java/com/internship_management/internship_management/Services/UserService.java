package com.internship_management.internship_management.Services;

import com.internship_management.internship_management.Entities.User;
import com.internship_management.internship_management.Repositories.UserRepository;
import com.internship_management.internship_management.dto.UserDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

    private UserRepository userRepository;

    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Convert User to User DTO
    private UserDTO mapToDTO(User user){
        return new UserDTO(user.getId(), user.getEmail(), user.getPassword(), user.getUserRole());
    }

    // Convert User DTO to User
    private User mapToEntity(UserDTO userDTO){
        return new User(userDTO.getId(), userDTO.getEmail(), userDTO.getPassword(), userDTO.getUserRole());
    }

    public List<UserDTO> getALLAppUsers() {
        return userRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    };

    // MUSS HIER etwas returned werden? Wie bestätige ich dem Frontend, dass der User erstellt wurde
    public UserDTO saveUser(UserDTO userDTO) {
        User user = mapToEntity(userDTO);
        User savedUser = userRepository.save(user);
        return mapToDTO(savedUser);
    }
}
