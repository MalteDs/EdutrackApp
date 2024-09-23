package com.example.demo.services.impl;

import com.example.demo.exeptions.InvalidArgumentException;
import com.example.demo.exeptions.UserAlreadyExistsException;
import com.example.demo.model.User;
import com.example.demo.repositories.AuthenticationRepository;
import com.example.demo.services.interfaces.AuthenticationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthenticationServiceImpl implements AuthenticationService {

    @Autowired
    private AuthenticationRepository authenticationRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void registerUser(String username, String password) {
        if (username == null || username.trim().isEmpty()) {
            throw new InvalidArgumentException("Username cannot be null or empty");
        }
        if (password == null || password.trim().isEmpty()) {
            throw new InvalidArgumentException("Password cannot be null or empty");
        }
        if (authenticationRepository.findByUsername(username) != null) {
            throw new UserAlreadyExistsException("Username already exists");
        }

        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password));
        authenticationRepository.save(user);
    }

    @Override
    public User authenticateUser(String username, String password) {
        User user = authenticationRepository.findByUsername(username);
        if (user != null && passwordEncoder.matches(password, user.getPassword())) {
            return user;
        }
        return null;
    }
}