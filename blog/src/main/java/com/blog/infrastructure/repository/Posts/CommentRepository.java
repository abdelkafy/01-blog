package com.blog.infrastructure.repository.Posts;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.blog.infrastructure.entity.Comment;

public interface CommentRepository extends JpaRepository<Comment,Long> {

    List<Comment> findByPostIdOrderByIdAsc(Long postId);
}
