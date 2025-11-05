package com.example.socialmedia.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.Instant;

@Data
public class PostDtos {
    @Data
    public static class CreatePostRequest {
        @NotBlank
        private String content;
    }

    @Data
    public static class PostResponse {
        private Long id;
        private String content;
        private String username;
        private long likeCount;
        private Instant createdAt;
    }
}


