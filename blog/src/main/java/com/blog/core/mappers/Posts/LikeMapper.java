package com.blog.core.mappers.Posts;

import java.util.UUID;

import org.springframework.stereotype.Component;

import com.blog.infrastructure.entity.PostLike;

@Component
public class LikeMapper {
    public PostLike toEntity(Long postId,UUID userId){
        PostLike like = new PostLike();
        like.setPostId(postId);
        like.setUserId(userId);
        return like;
    }
}
