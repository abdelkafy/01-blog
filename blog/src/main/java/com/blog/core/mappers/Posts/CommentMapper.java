package com.blog.core.mappers.Posts;

import org.springframework.stereotype.Component;

import com.blog.infrastructure.entity.Comment;
import com.blog.models.dto.in.Posts.CreateCommentRequestDTO;

@Component 
public class CommentMapper {
   public Comment toEntity(CreateCommentRequestDTO createCommentRequestDTO){
        Comment comment = new Comment();
        comment.setContent(createCommentRequestDTO.content());
        comment.setPostId(createCommentRequestDTO.postId());
        comment.setImagePath(createCommentRequestDTO.image().getName());
        return comment;
    }
}
