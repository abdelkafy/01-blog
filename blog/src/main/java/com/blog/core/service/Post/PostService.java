package com.blog.core.service.Post;

import com.blog.infrastructure.entity.Post;
import com.blog.infrastructure.repository.Posts.PostRepository;
import com.blog.models.dto.in.Posts.CreatePostRequestDTO;
import com.blog.models.dto.out.Posts.PostResponseDTO;

public class PostService {
    private PostRepository postRepository;
    public PostService(PostRepository postRepository){
        this.postRepository=postRepository;
    }
    public PostResponseDTO[] getPosts(){
return null;
    }
    public void createPost(CreatePostRequestDTO createPostRequestDTO){
        Post post = new Post();
        post.setContent(createPostRequestDTO.content());
        post.setTitle(createPostRequestDTO.title());
        post.setImagePath(createPostRequestDTO.image().getName());
        postRepository.save(post);
    }
}
