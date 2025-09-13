package com.stocky.rewards.service;

import com.stocky.rewards.entity.User;
import com.stocky.rewards.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    UserRepository userRepository;

    public User createUser(User user)
    {
        Optional<User> existingUser = userRepository.findByEmail(user.getEmail());
        if (existingUser.isPresent()) {
            throw new RuntimeException("User with this given email already exists");
        }
        user.setCreatedAt(LocalDateTime.now());
        return userRepository.save(user);
    }
}
