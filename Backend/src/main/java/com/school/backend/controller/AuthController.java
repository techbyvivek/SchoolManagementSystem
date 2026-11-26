package com.school.backend.controller;

import com.school.backend.dto.ApiResponse;
import com.school.backend.dto.LoginRequest;
import com.school.backend.dto.LoginResponse;
import com.school.backend.entity.User;
import com.school.backend.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        Optional<User> userOpt = userService.login(request.getUsername(), request.getPassword());
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            return ResponseEntity.ok(new LoginResponse(true, "Login successful", user));
        } else {
            return ResponseEntity.status(401).body(new LoginResponse(false, "Invalid username or password", null));
        }
    }

    @GetMapping("/users")
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<User>> register(@RequestBody User user) {
        try {
            User created = userService.register(user);
            return ResponseEntity.ok(ApiResponse.ok("User registered successfully", created));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }

    @PostMapping("/change-password")
    public ResponseEntity<ApiResponse<String>> changePassword(@RequestBody Map<String, String> payload) {
        String username = payload.get("username");
        String oldPassword = payload.get("oldPassword");
        String newPassword = payload.get("newPassword");

        boolean changed = userService.changePassword(username, oldPassword, newPassword);
        if (changed) {
            return ResponseEntity.ok(ApiResponse.ok("Password updated successfully", "OK"));
        } else {
            return ResponseEntity.badRequest().body(ApiResponse.error("Invalid username or old password"));
        }
    }
}
