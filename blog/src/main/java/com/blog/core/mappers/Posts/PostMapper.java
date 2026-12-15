package com.blog.core.mappers.Posts;

import org.springframework.stereotype.Component;

import com.blog.infrastructure.entity.Post;
import com.blog.models.dto.in.Posts.CreatePostRequestDTO;

@Component 
public class PostMapper {
    public Post toEntity(CreatePostRequestDTO createPostRequestDTO){
        Post post = new Post();
        post.setContent(createPostRequestDTO.content());
        post.setTitle(createPostRequestDTO.title());
        post.setImagePath(createPostRequestDTO.image().getName());
        return post;
    }
}
