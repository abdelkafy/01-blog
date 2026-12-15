package com.blog.core.service.Post;

import org.springframework.stereotype.Service;

import com.blog.core.mappers.Posts.CommentMapper;
import com.blog.infrastructure.entity.Comment;
import com.blog.infrastructure.repository.Posts.CommentRepository;
import com.blog.models.dto.in.Posts.CreateCommentRequestDTO;

@Service
public class CommentService {
    private CommentRepository commentRepository;
    private CommentMapper commentMapper;
    public CommentService(CommentRepository commentRepository,CommentMapper commentMapper){
        this.commentRepository=commentRepository;
        this.commentMapper=commentMapper;
    }
    public void CreateComment(CreateCommentRequestDTO createCommentRequestDTO){
        Comment comment=commentMapper.toEntity(createCommentRequestDTO);
        commentRepository.save(comment);
    }
}
