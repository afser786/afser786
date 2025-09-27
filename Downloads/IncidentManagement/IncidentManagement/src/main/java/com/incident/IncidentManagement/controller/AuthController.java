package com.incident.IncidentManagement.controller;

import com.incident.IncidentManagement.dto.AuthRequest;
import com.incident.IncidentManagement.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    @PostMapping("/register")
    public String register(@RequestBody AuthRequest req) {
        userService.register(req.getUsername(), req.getPassword(), "USER");
        return "User registered successfully!";
    }

    @PostMapping("/login")
    public String login(@RequestBody AuthRequest req) {
        boolean valid = userService.validateUser(req.getUsername(), req.getPassword());
        if (valid) {
            return "Login successful";
        }
        return "Invalid credentials";
    }
}
