package com.blog.infrastructure.repository.Posts;

import org.springframework.data.jpa.repository.JpaRepository;

import com.blog.infrastructure.entity.Comment;

public interface CommentRepository extends JpaRepository<Comment,Long> {

 
}