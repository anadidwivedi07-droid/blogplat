package com.example.blog.service.impl;

import com.example.blog.dto.PostDtos.CreateOrUpdate;
import com.example.blog.entity.Post;
import com.example.blog.entity.User;
import com.example.blog.repository.PostRepository;
import com.example.blog.repository.UserRepository;
import com.example.blog.service.PostService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Service
public class PostServiceImpl implements PostService {

    private final PostRepository posts;
    private final UserRepository users;

    public PostServiceImpl(PostRepository posts, UserRepository users) {
        this.posts = posts; this.users = users;
    }

    @Override @Transactional
    public Post create(CreateOrUpdate dto, String username) {
        User author = users.findByUsername(username).orElseThrow(() -> new IllegalArgumentException("User not found"));
        Post p = Post.builder()
                .title(dto.title)
                .content(dto.content)
                .published(Boolean.TRUE.equals(dto.published))
                .author(author)
                .build();
        return posts.save(p);
    }

    @Override @Transactional
    public Post update(Long id, CreateOrUpdate dto, String username) {
        Post p = posts.findById(id).orElseThrow(() -> new IllegalArgumentException("Post not found"));
        if (p.getAuthor() == null || !p.getAuthor().getUsername().equals(username)) {
            throw new IllegalStateException("Not the owner");
        }
        p.setTitle(dto.title);
        p.setContent(dto.content);
        p.setPublished(Boolean.TRUE.equals(dto.published));
        p.setUpdatedAt(Instant.now());
        return posts.save(p);
    }

    @Override @Transactional
    public void delete(Long id, String username) {
        Post p = posts.findById(id).orElseThrow(() -> new IllegalArgumentException("Post not found"));
        if (p.getAuthor() == null || !p.getAuthor().getUsername().equals(username)) {
            throw new IllegalStateException("Not the owner");
        }
        posts.delete(p);
    }

    @Override public Post get(Long id) { return posts.findById(id).orElseThrow(() -> new IllegalArgumentException("Post not found")); }

    @Override public Page<Post> list(Pageable pageable) { return posts.findByPublishedTrue(pageable); }
}

