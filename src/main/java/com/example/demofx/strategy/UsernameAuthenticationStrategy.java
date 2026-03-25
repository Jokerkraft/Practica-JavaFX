package com.example.demofx.strategy;

import com.example.demofx.model.User;
import com.example.demofx.repository.UserRepository;

import java.util.Optional;

public class UsernameAuthenticationStrategy implements AuthenticationStrategy {
    @Override
    public Optional<User> findUser(UserRepository userRepository, String identifier) {
        return userRepository.findByUsername(identifier);
    }
}
