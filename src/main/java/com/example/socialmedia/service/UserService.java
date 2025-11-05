package com.example.socialmedia.service;

import com.example.socialmedia.entity.Post;
import com.example.socialmedia.entity.User;
import com.example.socialmedia.repository.CommentRepository;
import com.example.socialmedia.repository.PostLikeRepository;
import com.example.socialmedia.repository.PostRepository;
import com.example.socialmedia.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PostRepository postRepository;
    private final PostLikeRepository likeRepository;
    private final CommentRepository commentRepository;

    @Transactional
    public void deleteCurrentUser(String username) {
        User user = userRepository.findByUsername(username)
            .orElseThrow(() -> new EntityNotFoundException("User not found"));

        // Remove user's likes and comments across the app
        likeRepository.deleteByUser(user);
        commentRepository.deleteByUser(user);

        // Remove likes/comments on user's posts, then delete posts
        List<Post> posts = postRepository.findAllByUser(user);
        for (Post p : posts) {
            likeRepository.deleteByPost(p);
            commentRepository.deleteByPost(p);
        }
        postRepository.deleteByUser(user);

        // Finally delete the user
        userRepository.delete(user);
    }
}


