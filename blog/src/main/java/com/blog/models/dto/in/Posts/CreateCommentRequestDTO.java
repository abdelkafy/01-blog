package com.blog.models.dto.in.Posts;

import org.springframework.web.multipart.MultipartFile;

    public record CreateCommentRequestDTO(Long postId,String content,MultipartFile image) {
        
    }
