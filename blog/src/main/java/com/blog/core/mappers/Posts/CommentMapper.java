package com.blog.core.mappers.Posts;

import java.util.UUID;

import org.springframework.stereotype.Component;

import com.blog.infrastructure.entity.Comment;
import com.blog.models.dto.in.Posts.CreateCommentRequestDTO;
import com.blog.models.dto.out.Posts.CommentResponseDTO;

@Component
public class CommentMapper {
   public Comment toEntity(CreateCommentRequestDTO createCommentRequestDTO,String imageName,UUID authorId,String authorName){
        Comment comment = new Comment();
        comment.setContent(createCommentRequestDTO.content());
        comment.setPostId(createCommentRequestDTO.postId());
        comment.setImagePath(imageName);
        comment.setAuthorId(authorId);
        comment.setAuthorName(authorName);
        return comment;
    }
    public CommentResponseDTO toResponseDTO(Comment comment){
        return new CommentResponseDTO(
                comment.getId().intValue(),
                comment.getPostId(),
                comment.getContent(),
                comment.getImagePath(),
                comment.getAuthorName());
    }
}
