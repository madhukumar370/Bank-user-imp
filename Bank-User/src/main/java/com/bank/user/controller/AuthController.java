package com.bank.user.controller;

import org.springframework.web.bind.annotation.*;
import com.bank.user.dto.*;
import com.bank.user.service.UserService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService service;

    public AuthController(UserService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public void register(@RequestBody RegisterRequest request) {
        service.register(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {
        return new AuthResponse(service.login(request));
    }

    @GetMapping("/profile")
    public UserProfileResponse profile(@RequestHeader("Authorization") String auth) {
        String username = auth.substring(7);
        return service.getProfile(username);
    }
}

