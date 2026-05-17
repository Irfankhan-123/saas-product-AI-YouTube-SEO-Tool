package com.YouTubeTools.auth;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    // REGISTER
    public Object register(Map<String, String> body) {

        String name = body.get("name");
        String email = body.get("email");
        String password = body.get("password");

        if (name == null || email == null || password == null ||
                name.isBlank() || email.isBlank() || password.isBlank()) {

            return Map.of(
                    "success", false,
                    "message", "All fields required"
            );
        }

        User existingUser = userRepository.findByEmail(email);

        if (existingUser != null) {
            return Map.of(
                    "success", false,
                    "message", "Email already exists"
            );
        }

        User user = new User(name, email, password);

        userRepository.save(user);

        return Map.of(
                "success", true,
                "message", "Registration successful"
        );
    }

    // LOGIN
    public Object login(String email, String password) {

        User user = userRepository.findByEmail(email);

        if (user == null) {
            return Map.of(
                    "success", false,
                    "message", "User not found"
            );
        }

        if (!user.getPassword().equals(password)) {
            return Map.of(
                    "success", false,
                    "message", "Wrong password"
            );
        }

        return Map.of(
                "success", true,
                "message", "Login successful",
                "name", user.getName(),
                "email", user.getEmail()
        );
    }
}