package com.example.socialmedia.service;

import com.example.socialmedia.dto.PostDtos;
import com.example.socialmedia.entity.Post;
import com.example.socialmedia.entity.PostLike;
import com.example.socialmedia.entity.User;
import com.example.socialmedia.repository.PostLikeRepository;
import com.example.socialmedia.repository.PostRepository;
import com.example.socialmedia.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PostService {
    private final PostRepository postRepository;
    private final UserRepository userRepository;
    private final PostLikeRepository likeRepository;

    public Post create(String username, PostDtos.CreatePostRequest request) {
        User user = userRepository.findByUsername(username)
            .orElseThrow(() -> new EntityNotFoundException("User not found"));
        Post post = Post.builder().content(request.getContent()).user(user).build();
        return postRepository.save(post);
    }

    public List<PostDtos.PostResponse> listAll() {
        return postRepository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    private PostDtos.PostResponse toDto(Post post) {
        PostDtos.PostResponse dto = new PostDtos.PostResponse();
        dto.setId(post.getId());
        dto.setContent(post.getContent());
        dto.setUsername(post.getUser().getUsername());
        dto.setCreatedAt(post.getCreatedAt());
        dto.setLikeCount(likeRepository.countByPost(post));
        return dto;
    }

    @Transactional
    public void deletePost(String username, Long postId) {
        Post post = postRepository.findById(postId)
            .orElseThrow(() -> new EntityNotFoundException("Post not found"));
        if (!post.getUser().getUsername().equals(username)) {
            throw new EntityNotFoundException("Post not found");
        }
        likeRepository.deleteByPost(post);
        // Comments can be added later; ensure cleanup if comments feature is used
        postRepository.delete(post);
    }

    @Transactional
    public long like(String username, Long postId) {
        User user = userRepository.findByUsername(username)
            .orElseThrow(() -> new EntityNotFoundException("User not found"));
        Post post = postRepository.findById(postId)
            .orElseThrow(() -> new EntityNotFoundException("Post not found"));

        if (likeRepository.findByUserAndPost(user, post).isEmpty()) {
            PostLike like = PostLike.builder()
                .user(user)
                .post(post)
                .build();
            likeRepository.save(like);
        }

        // Return the updated like count
        return likeRepository.countByPost(post);
    }
}


