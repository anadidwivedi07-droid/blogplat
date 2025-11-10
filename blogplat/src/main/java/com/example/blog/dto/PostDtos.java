package com.example.blog.dto;

import jakarta.validation.constraints.NotBlank;

public class PostDtos {
    public static class CreateOrUpdate {
        @NotBlank public String title;
        @NotBlank public String content;
        public Boolean published = false;
    }
}
