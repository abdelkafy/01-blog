package com.blog.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.blog.core.service.Post.CommentService;
import com.blog.models.dto.in.Posts.CreateCommentRequestDTO;
import com.blog.models.dto.out.Posts.CommentResponseDTO;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;



@RestController
@RequestMapping ("/api/comments")
public class CommentController {
    private CommentService commentService;
    public  CommentController(CommentService commentService){
        this.commentService=commentService;
    }
    @PostMapping("/create")
    public void CreateComment(CreateCommentRequestDTO createCommentRequestDTO, Authentication authentication) {
        commentService.CreateComment(createCommentRequestDTO, authentication.getName());
    }
    @GetMapping
    public CommentResponseDTO[] GetComments(@RequestParam Long postId) {
        return commentService.getComments(postId);
    }


}
