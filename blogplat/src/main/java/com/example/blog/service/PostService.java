package com.example.blog.service;

import com.example.blog.dto.PostDtos.CreateOrUpdate;
import com.example.blog.entity.Post;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface PostService {
    Post create(CreateOrUpdate dto, String username);
    Post update(Long id, CreateOrUpdate dto, String username);
    void delete(Long id, String username);
    Post get(Long id);
    Page<Post> list(Pageable pageable);
}
