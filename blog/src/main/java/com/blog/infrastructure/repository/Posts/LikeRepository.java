package com.blog.infrastructure.repository.Posts;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.blog.infrastructure.entity.PostLike;

public interface LikeRepository extends JpaRepository<PostLike,Long> {

    Optional<PostLike> findByPostIdAndUserId(Long postId, UUID userId);

    long countByPostId(Long postId);

    boolean existsByPostIdAndUserId(Long postId, UUID userId);
}
