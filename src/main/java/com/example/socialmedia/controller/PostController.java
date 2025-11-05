package com.example.socialmedia.controller;

import com.example.socialmedia.dto.PostDtos;
import com.example.socialmedia.entity.Post;
import com.example.socialmedia.service.PostService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.security.Principal;

@RestController
@RequestMapping("/api/posts")
@RequiredArgsConstructor
public class PostController {
    private final PostService postService;

    @PostMapping
    public ResponseEntity<Post> create(Principal principal,
                                       @Valid @RequestBody PostDtos.CreatePostRequest request) {
        if (principal == null) {
            return ResponseEntity.status(401).build();
        }
        return ResponseEntity.ok(postService.create(principal.getName(), request));
    }

    @GetMapping
    public ResponseEntity<List<PostDtos.PostResponse>> list() {
        return ResponseEntity.ok(postService.listAll());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(Principal principal, @PathVariable("id") Long id) {
        if (principal == null) {
            return ResponseEntity.status(401).build();
        }
        postService.deletePost(principal.getName(), id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/like")
    public ResponseEntity<Long> like(Principal principal, @PathVariable("id") Long id) {
        if (principal == null) {
            return ResponseEntity.status(401).build();
        }
        long count = postService.like(principal.getName(), id);
        return ResponseEntity.ok(count);
    }
}


