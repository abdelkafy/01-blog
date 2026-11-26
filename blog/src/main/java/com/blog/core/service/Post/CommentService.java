package com.blog.core.service.Post;

import com.blog.infrastructure.repository.Posts.CommentRepository;

public class CommentService {
    private CommentRepository commentRepository;
    public CommentService(CommentRepository commentRepository){
        this.commentRepository=commentRepository;
    }
}
