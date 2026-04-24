package com.ecommerce.controller;

import com.ecommerce.model.entity.User;
import com.ecommerce.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping("/auth/register")
    public ResponseEntity<User> register(@RequestBody User user) {
        return ResponseEntity.ok(userService.registerUser(user));
    }
    
    @PostMapping("/auth/login")
    public ResponseEntity<String> login() {
        return ResponseEntity.ok("Login endpoint - JWT not implemented yet");
    }

    @GetMapping("/users/profile")
    public ResponseEntity<User> getProfile(@RequestParam Long id) {
        return ResponseEntity.ok(userService.getUserById(id));
    }
}
