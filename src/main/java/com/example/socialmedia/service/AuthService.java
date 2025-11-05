package com.example.socialmedia.service;

import com.example.socialmedia.dto.AuthDtos;
import com.example.socialmedia.entity.User;
import com.example.socialmedia.repository.UserRepository;
import jakarta.persistence.EntityExistsException;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public User register(AuthDtos.RegisterRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new EntityExistsException("Username already taken");
        }
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new EntityExistsException("Email already registered");
        }
        User user = User.builder()
            .username(request.getUsername())
            .email(request.getEmail())
            .passwordHash(passwordEncoder.encode(request.getPassword()))
            .build();
        return userRepository.save(user);
    }

    public String login(AuthDtos.LoginRequest request) {
        User user = userRepository.findByUsername(request.getUsername())
            .orElseThrow(() -> new EntityNotFoundException("Invalid credentials"));
        if (!passwordEncoder.matches(request.getPassword(), user.getPasswordHash())) {
            throw new EntityNotFoundException("Invalid credentials");
        }
        return jwtService.generateToken(user.getUsername());
    }
}


