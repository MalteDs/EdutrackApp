package com.example.demo.services.interfaces;

import com.example.demo.model.User;

public interface AuthenticationService {
    void registerUser(String username, String password);
    User authenticateUser(String username, String password);
}