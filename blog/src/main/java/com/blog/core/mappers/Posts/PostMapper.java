package com.blog.core.mappers.Posts;

import java.util.UUID;

import org.springframework.stereotype.Component;

import com.blog.infrastructure.entity.Post;
import com.blog.models.dto.in.Posts.CreatePostRequestDTO;
import com.blog.models.dto.out.Posts.PostResponseDTO;

@Component 
public class PostMapper {
    public Post toEntity(CreatePostRequestDTO createPostRequestDTO,String imageName,UUID authorId,String authorName){
        Post post = new Post();
        post.setContent(createPostRequestDTO.content());
        post.setTitle(createPostRequestDTO.title());
        post.setImagePath(imageName);
        post.setAuthorId(authorId);
        post.setAuthorName(authorName);
        return post;
    }
    public PostResponseDTO toResponseDTO(Post post,long likes,boolean likedByMe){
        return new PostResponseDTO(
                post.getId().intValue(),
                post.getTitle(),
                post.getContent(),
                post.getImagePath(),
                post.getAuthorName(),
                likes,
                likedByMe);
    }
}
