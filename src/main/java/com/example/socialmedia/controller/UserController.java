package com.example.socialmedia.controller;

import com.example.socialmedia.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @DeleteMapping("/me")
    public ResponseEntity<Void> deleteSelf(Principal principal) {
        if (principal == null) {
            return ResponseEntity.status(401).build();
        }
        userService.deleteCurrentUser(principal.getName());
        return ResponseEntity.noContent().build();
    }
}


