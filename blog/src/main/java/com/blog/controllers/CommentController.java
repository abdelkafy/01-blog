package com.blog.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.blog.core.service.Post.CommentService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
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
    public String CreateComment(@RequestBody String entity) {
        //TODO: process POST request
        
        return entity;
    }
    @GetMapping("/")
    public String GetComments(@RequestParam String param) {
        return new String();
    }
    
    
}
