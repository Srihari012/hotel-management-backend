package com.hotel_management.backend.service;

import com.hotel_management.backend.model.User;
import com.hotel_management.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public User registerUser(User user){
        if(userRepository.existsByUsername(user.getUsername())){
            throw new DuplicateKeyException("User Already exists");
        }
        user.setRole("USER");
        return userRepository.save(user);
    }


    public User validateUserLogin(String username, String password) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not Found"));
        if (!user.getPassword().equals(password)) {
            throw new RuntimeException("Invalid Password");
        }
        return user;
    }

}
