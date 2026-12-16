package com.blog.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.blog.core.service.Post.PostService;
import com.blog.models.dto.in.Posts.CreatePostRequestDTO;
import com.blog.models.dto.out.Posts.PostResponseDTO;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController 
@RequestMapping ("/api/posts")
public class PostController {
    private PostService postService;
    public PostController(PostService postService){
        this.postService=postService;
    }
    @GetMapping
    public PostResponseDTO[] getPosts(@RequestParam(required = false) Long lastId) {
        return postService.getPosts(lastId);
    }
    @PostMapping("/create")
    public void createPost(CreatePostRequestDTO createPostRequestDTO, Authentication authentication) {
        postService.createPost(createPostRequestDTO, authentication.getName());
    }
    
}
