package com.example.blog.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class AuthDtos {
    public static class Register {
        @NotBlank public String username;
        @Email @NotBlank public String email;
        @NotBlank public String password;
    }
    public static class Login {
        @NotBlank public String username;
        @NotBlank public String password;
    }
    public static class Token {
        public String token;
        public String tokenType = "Bearer";
        public long expiresIn;
        public Token(String token, long expiresIn) {
            this.token = token; this.expiresIn = expiresIn;
        }
    }
}
