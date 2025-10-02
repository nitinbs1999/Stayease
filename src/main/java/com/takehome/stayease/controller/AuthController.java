package com.takehome.stayease.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.takehome.stayease.dtos.AuthResponse;
import com.takehome.stayease.dtos.UserLoginRequest;
import com.takehome.stayease.dtos.UserRegisterRequest;
import com.takehome.stayease.service.UserService;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    // Register new user
    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody UserRegisterRequest request) {
        AuthResponse response=userService.registerUser(request);
        return ResponseEntity.ok(response);
    }

    // User login
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody UserLoginRequest request) {
        AuthResponse response=userService.loginUser(request);
        return ResponseEntity.ok(response);
    }
}
