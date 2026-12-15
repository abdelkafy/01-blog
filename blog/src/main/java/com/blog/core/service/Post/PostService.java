package com.blog.core.service.Post;

import com.blog.core.mappers.Posts.PostMapper;
import com.blog.infrastructure.entity.Post;
import com.blog.infrastructure.repository.Posts.PostRepository;
import com.blog.models.dto.in.Posts.CreatePostRequestDTO;
import com.blog.models.dto.out.Posts.PostResponseDTO;

public class PostService {
    private PostRepository postRepository;
    private PostMapper postMapper;

    public PostService(PostRepository postRepository,PostMapper postMapper){
        this.postRepository=postRepository;
        this.postMapper=postMapper;
    }
    public PostResponseDTO[] getPosts(){
return null;
    }
    public void createPost(CreatePostRequestDTO createPostRequestDTO){
        Post post = postMapper.toEntity(createPostRequestDTO);
        postRepository.save(post);
    }
}
