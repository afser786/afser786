package com.kafka.ChatApplication.controller;

import com.kafka.ChatApplication.model.Users;
import com.kafka.ChatApplication.repo.UserRepo;
import com.kafka.ChatApplication.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
//@CrossOrigin(origins = "http://192.168.31.23:3000")

public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private UserRepo userRepo;

    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);

    // Test endpoint
    @GetMapping
    public String getUser() {
        return "Hello World";
    }

    // Registration
    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody Users user){
        if(userRepo.findByUsername(user.getUsername()) != null){
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("Username already exists");
        }
        Users saved = userService.create(user);
        saved.setPassword(null); // hide password
        return ResponseEntity.ok(saved);
    }

    // Login
    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody Users user){
        Users existingUser = userRepo.findByUsername(user.getUsername());
        if(existingUser == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("User not found");
        }

        if(!encoder.matches(user.getPassword(), existingUser.getPassword())){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Invalid password");
        }

        existingUser.setPassword(null);
        return ResponseEntity.ok(existingUser);
    }

    @GetMapping("/user")
    public ResponseEntity<?> getUserDetails(@RequestParam String username) {
        Users existingUser = userRepo.findByUsername(username);
        if (existingUser == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("User not found");
        }
        return null;
    }
}
