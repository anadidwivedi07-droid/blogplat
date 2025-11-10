package com.example.blog.controller;

import com.example.blog.dto.PostDtos.CreateOrUpdate;
import com.example.blog.entity.Post;
import com.example.blog.service.PostService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/posts")
public class PostController {
    private final PostService posts;
    public PostController(PostService posts){ this.posts = posts; }

    @GetMapping
    @Operation(summary="List published posts")
    public Page<Post> list(Pageable pageable){ return posts.list(pageable); }

    @GetMapping("/{id}")
    @Operation(summary="Get a post by ID")
    public Post get(@PathVariable Long id){ return posts.get(id); }

    @PostMapping
    @SecurityRequirement(name = "bearerAuth")
    @Operation(summary="Create a post (authenticated)")
    public ResponseEntity<Post> create(@Validated @RequestBody CreateOrUpdate dto, Authentication auth){
        return ResponseEntity.ok(posts.create(dto, auth.getName()));
    }

    @PutMapping("/{id}")
    @SecurityRequirement(name = "bearerAuth")
    @Operation(summary="Update own post (authenticated)")
    public Post update(@PathVariable Long id, @Validated @RequestBody CreateOrUpdate dto, Authentication auth){
        return posts.update(id, dto, auth.getName());
    }

    @DeleteMapping("/{id}")
    @SecurityRequirement(name = "bearerAuth")
    @Operation(summary="Delete own post (authenticated)")
    public ResponseEntity<Void> delete(@PathVariable Long id, Authentication auth){
        posts.delete(id, auth.getName());
        return ResponseEntity.noContent().build();
    }
}
