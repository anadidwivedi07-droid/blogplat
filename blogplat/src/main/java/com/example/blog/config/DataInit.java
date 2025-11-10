package com.example.blog.config;

import com.example.blog.entity.Role;
import com.example.blog.entity.User;
import com.example.blog.repository.RoleRepository;
import com.example.blog.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInit {
    @Bean
    CommandLineRunner seed(UserRepository users, RoleRepository roles, PasswordEncoder pe) {
        return args -> {
            Role roleUser = roles.findByName("ROLE_USER")
                    .orElseGet(() -> roles.save(Role.builder().name("ROLE_USER").build()));
            users.findByUsername("alice").orElseGet(() -> {
                User u = User.builder()
                        .username("alice")
                        .email("alice@example.com")
                        .password(pe.encode("password"))
                        .build();
                u.getRoles().add(roleUser);
                return users.save(u);
            });
        };
    }
}
