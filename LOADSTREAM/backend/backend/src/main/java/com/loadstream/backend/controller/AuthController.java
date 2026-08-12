package com.loadstream.backend.controller;

import com.loadstream.backend.model.User;
import com.loadstream.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*") 
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    // THIS METHOD ERASES THE WHITELABEL ERROR PAGE
    @GetMapping("/status")
    public String checkStatus() {
        return "Backend is running successfully for shantanu!";
    }

    @PostMapping("/signup")
    public ResponseEntity<String> register(@RequestBody User user) {
        // Enforce small letters rule
        if (user.getUsername() != null) {
            user.setUsername(user.getUsername().toLowerCase());
        }

        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            return ResponseEntity.badRequest().body("Username taken!");
        }
        
        userRepository.save(user);
        return ResponseEntity.ok("Success!");
    }

    @PostMapping("/login")
    public ResponseEntity<String> loginUser(@RequestBody User user) {
        return userRepository.findByEmail(user.getEmail())
            .map(dbUser -> {
                if (dbUser.getPassword().equals(user.getPassword())) {
                    return ResponseEntity.ok("Login successful!");
                } else {
                    return ResponseEntity.status(401).body("Incorrect password.");
                }
            })
            .orElse(ResponseEntity.status(401).body("Email not found."));
    }
}