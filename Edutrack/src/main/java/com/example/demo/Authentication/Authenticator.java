package com.example.demo.Authentication;

import java.util.Scanner;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.example.demo.services.interfaces.AuthenticationService;
import com.example.demo.model.User;
import com.example.demo.repositories.AuthenticationRepository; 

@Component
public class Authenticator implements CommandLineRunner {

    private static final Logger logger = LoggerFactory.getLogger(Authenticator.class);

    @Autowired
    private AuthenticationService authenticationService;
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private AuthenticationRepository authenticationRepository;

    public boolean authenticate(String username, String password) {
        User user = authenticationRepository.findByUsername(username);
        if (user != null) {
            return passwordEncoder.matches(password, user.getPassword());
        }
        return false;
    }

    @Override
    public void run(String... args) throws Exception {
        try (Scanner scanner = new Scanner(System.in)) {
            logger.info("Register a new user");
            logger.info("Username: ");
            String username = scanner.nextLine();
            logger.info("Password: ");
            String password = scanner.nextLine();

            authenticationService.registerUser(username, password);
            logger.info("User registered successfully!");

            logger.info("Login");
            logger.info("Username: ");
            String loginUsername = scanner.nextLine();
            logger.info("Password: ");
            String loginPassword = scanner.nextLine();

            User user = authenticationService.authenticateUser(loginUsername, loginPassword);
            if (user != null) {
                logger.info("Login successful!");
            } else {
                logger.info("Login failed!");
            }
        } catch (Exception e) {
            logger.error("An error occurred: ", e);
        }
    }
}