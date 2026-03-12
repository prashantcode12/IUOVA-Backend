package com.iuova.iuova_backend.controller;

import com.iuova.iuova_backend.model.dto.request.LoginRequest;
import com.iuova.iuova_backend.model.dto.request.RegisterRequest;
import com.iuova.iuova_backend.model.dto.response.LoginResponse;
import com.iuova.iuova_backend.service.AuthService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {
        return authService.login(request);
    }
}