package com.sneha.pricingengine.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.sneha.pricingengine.entity.User;
import com.sneha.pricingengine.service.AuthService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody User user) {

        authService.registerUser(user);

        return ResponseEntity.ok("User registered successfully");
    }
}
