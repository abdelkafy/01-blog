package com.blog.models.dto.in.Posts;

import org.springframework.web.multipart.MultipartFile;

public record CreatePostRequestDTO(String title,String content,MultipartFile image) {
    
}
