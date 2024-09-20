package com.example.demo.Authentication;

import java.util.Scanner;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.example.demo.services.interfaces.AuthenticationService;

@Component
public class Authenticator implements CommandLineRunner {

    private static final Logger logger = LoggerFactory.getLogger(Authenticator.class);

    @Autowired
    private AuthenticationService authenticationService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        try (Scanner scanner = new Scanner(System.in)) {
            logger.info("Register a new user");

            System.out.print("Username: ");
            String username = null;
            if (scanner.hasNextLine()) {
                username = scanner.nextLine();
            } else {
                logger.error("No input found for username.");
                return;
            }

            System.out.print("Password: ");
            String password = null;
            if (scanner.hasNextLine()) {
                password = scanner.nextLine();
            } else {
                logger.error("No input found for password.");
                return;
            }

            // Codificar la contraseña
            String encodedPassword = passwordEncoder.encode(password);

            // Registrar el usuario
            authenticationService.registerUser(username, encodedPassword);
        }
        logger.info("User registered successfully");
    }
}