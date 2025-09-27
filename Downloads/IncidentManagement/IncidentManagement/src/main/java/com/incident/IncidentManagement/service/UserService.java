package com.incident.IncidentManagement.service;

import com.incident.IncidentManagement.model.Users;
import com.incident.IncidentManagement.repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepo repo;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);

    // Register new user
    public Users register(String username, String password, String role) {
        Users u = new Users();
        u.setUsername(username);
        u.setPassword(encoder.encode(password));
        u.setRole(role);
        return repo.save(u);
    }

    // Get user by username
    public Users getUserByUsername(String username) {
        return repo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    // Validate credentials
    public boolean validateUser(String username, String password) {
        try {
            Users u = getUserByUsername(username);
            return encoder.matches(password, u.getPassword());
        } catch (Exception e) {
            return false;
        }
    }
}
