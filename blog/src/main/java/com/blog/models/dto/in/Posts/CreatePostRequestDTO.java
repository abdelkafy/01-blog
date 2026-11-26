package com.blog.models.dto.in.Posts;

import java.io.File;

public record CreatePostRequestDTO(String title,String content,File image) {
    
}
