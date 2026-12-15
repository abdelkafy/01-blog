package com.blog.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.blog.core.service.Post.CommentService;
import com.blog.models.dto.in.Posts.CreateCommentRequestDTO;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;



@RestController
@RequestMapping ("/api/comments/")
public class CommentController {
    private CommentService commentService;
    public  CommentController(CommentService commentService){
        this.commentService=commentService;
    }
    @PostMapping("/create")
    public void CreateComment(CreateCommentRequestDTO createCommentRequestDTO) {
        commentService.CreateComment(createCommentRequestDTO);
    }
    @GetMapping("/")
    public String GetComments(@RequestParam String param) {
        return new String();
    }
    
    
}
