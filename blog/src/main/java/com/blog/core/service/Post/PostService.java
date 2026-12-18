package com.blog.core.service.Post;

import java.util.List;

import org.springframework.stereotype.Service;

import com.blog.core.mappers.Posts.PostMapper;
import com.blog.infrastructure.entity.Post;
import com.blog.infrastructure.entity.User;
import com.blog.infrastructure.repository.Auth.LoginRepository;
import com.blog.infrastructure.repository.Posts.LikeRepository;
import com.blog.infrastructure.repository.Posts.PostRepository;
import com.blog.models.dto.in.Posts.CreatePostRequestDTO;
import com.blog.models.dto.out.Posts.PostResponseDTO;

@Service
public class PostService {
    private PostRepository postRepository;
    private PostMapper postMapper;
    private LoginRepository loginRepository;
    private LikeRepository likeRepository;
    private ImageService imageService;

    public PostService(PostRepository postRepository,PostMapper postMapper,LoginRepository loginRepository,
            LikeRepository likeRepository,ImageService imageService){
        this.postRepository=postRepository;
        this.postMapper=postMapper;
        this.loginRepository=loginRepository;
        this.likeRepository=likeRepository;
        this.imageService=imageService;
    }
    public PostResponseDTO[] getPosts(Long lastId,String username){
        User user = loginRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        List<Post> posts = (lastId == null || lastId <= 0)
                ? postRepository.findTop10ByOrderByIdDesc()
                : postRepository.findTop10ByIdLessThanOrderByIdDesc(lastId);
        PostResponseDTO[] postResponseDTOs = new PostResponseDTO[posts.size()];
        for (int i = 0; i < posts.size(); i++) {
            Long postId = posts.get(i).getId();
            postResponseDTOs[i] = postMapper.toResponseDTO(posts.get(i),
                    likeRepository.countByPostId(postId),
                    likeRepository.existsByPostIdAndUserId(postId, user.getId()));
        }
        return postResponseDTOs;
    }
    public void createPost(CreatePostRequestDTO createPostRequestDTO,String username){
        String imageName = imageService.saveImage(createPostRequestDTO.image(),"Post");
        User user = loginRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        Post post = postMapper.toEntity(createPostRequestDTO,imageName,user.getId(),user.getUsername());
        postRepository.save(post);
    }
}
