package com.blog.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.blog.core.service.Post.LikeService;
import com.blog.core.service.Post.PostService;
import com.blog.models.dto.in.Posts.CreatePostRequestDTO;
import com.blog.models.dto.out.Posts.PostResponseDTO;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController 
@RequestMapping ("/api/posts")
public class PostController {
    private PostService postService;
    private LikeService likeService;
    public PostController(PostService postService,LikeService likeService){
        this.postService=postService;
        this.likeService=likeService;
    }
    @GetMapping
    public PostResponseDTO[] getPosts(@RequestParam(required = false) Long lastId, Authentication authentication) {
        return postService.getPosts(lastId, authentication.getName());
    }
    @PostMapping("/create")
    public void createPost(CreatePostRequestDTO createPostRequestDTO, Authentication authentication) {
        postService.createPost(createPostRequestDTO, authentication.getName());
    }
    @PostMapping("/{postId}/like")
    public void toggleLike(@PathVariable Long postId, Authentication authentication) {
        likeService.toggleLike(postId, authentication.getName());
    }
    
}
