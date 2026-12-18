package com.blog.core.service.Post;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.blog.core.mappers.Posts.LikeMapper;
import com.blog.infrastructure.entity.PostLike;
import com.blog.infrastructure.entity.User;
import com.blog.infrastructure.repository.Auth.LoginRepository;
import com.blog.infrastructure.repository.Posts.LikeRepository;
import com.blog.infrastructure.repository.Posts.PostRepository;

@Service
public class LikeService {
    private LikeRepository likeRepository;
    private LikeMapper likeMapper;
    private PostRepository postRepository;
    private LoginRepository loginRepository;
    public LikeService(LikeRepository likeRepository,LikeMapper likeMapper,
            PostRepository postRepository,LoginRepository loginRepository){
        this.likeRepository=likeRepository;
        this.likeMapper=likeMapper;
        this.postRepository=postRepository;
        this.loginRepository=loginRepository;
    }
    public void toggleLike(Long postId,String username){
        if (!postRepository.existsById(postId)) {
            throw new IllegalArgumentException("Post not found");
        }
        User user = loginRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        Optional<PostLike> like = likeRepository.findByPostIdAndUserId(postId, user.getId());
        if (like.isPresent()) {
            likeRepository.delete(like.get());
        } else {
            likeRepository.save(likeMapper.toEntity(postId, user.getId()));
        }
    }
}
