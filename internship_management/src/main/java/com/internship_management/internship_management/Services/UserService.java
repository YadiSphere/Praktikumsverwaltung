package com.internship_management.internship_management.Services;

import com.internship_management.internship_management.Entities.User;
import com.internship_management.internship_management.Repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private UserRepository userRepository;

    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> getAppUsers() {
        return userRepository.findAll();
    };

    //
    public void saveAppUser(User user) {
        userRepository.save(user);
    }

}
