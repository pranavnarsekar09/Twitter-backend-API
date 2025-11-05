package com.example.socialmedia.controller;

import com.example.socialmedia.dto.AuthDtos;
import com.example.socialmedia.entity.User;
import com.example.socialmedia.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody AuthDtos.RegisterRequest request) {
        User user = authService.register(request);
        return ResponseEntity.ok().body(user.getUsername());
    }

    @PostMapping("/login")
    public ResponseEntity<AuthDtos.AuthResponse> login(@Valid @RequestBody AuthDtos.LoginRequest request) {
        String token = authService.login(request);
        AuthDtos.AuthResponse resp = new AuthDtos.AuthResponse();
        resp.setToken(token);
        resp.setUsername(request.getUsername());
        return ResponseEntity.ok(resp);
    }
}


