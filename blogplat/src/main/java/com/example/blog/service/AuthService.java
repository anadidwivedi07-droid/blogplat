package com.example.blog.service;

import com.example.blog.dto.AuthDtos.*;

public interface AuthService {
    void register(Register req);
    Token login(Login req);
}
