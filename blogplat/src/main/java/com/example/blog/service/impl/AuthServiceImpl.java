package com.example.blog.service.impl;

import com.example.blog.dto.AuthDtos.*;
import com.example.blog.entity.Role;
import com.example.blog.entity.User;
import com.example.blog.repository.RoleRepository;
import com.example.blog.repository.UserRepository;
import com.example.blog.security.JwtTokenUtil;
import com.example.blog.service.AuthService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthServiceImpl implements AuthService {
    private final AuthenticationManager am;
    private final JwtTokenUtil jwt;
    private final UserRepository users;
    private final RoleRepository roles;
    private final PasswordEncoder pe;

    public AuthServiceImpl(AuthenticationManager am, JwtTokenUtil jwt, UserRepository users, RoleRepository roles, PasswordEncoder pe) {
        this.am = am; this.jwt = jwt; this.users = users; this.roles = roles; this.pe = pe;
    }

    @Override @Transactional
    public void register(Register r) {
        if (users.existsByUsername(r.username)) throw new IllegalArgumentException("Username already exists");
        if (users.existsByEmail(r.email)) throw new IllegalArgumentException("Email already exists");

        Role userRole = roles.findByName("ROLE_USER").orElseGet(() -> roles.save(Role.builder().name("ROLE_USER").build()));

        User u = User.builder()
                .username(r.username)
                .email(r.email)
                .password(pe.encode(r.password))
                .build();
        u.getRoles().add(userRole);
        users.save(u);
    }

    @Override
    public Token login(Login l) {
        var auth = am.authenticate(new UsernamePasswordAuthenticationToken(l.username, l.password));
        String token = jwt.generate(auth);
        return new Token(token, 3600);
    }
}
