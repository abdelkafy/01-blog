package com.blog.infrastructure.repository.Posts;

import org.springframework.data.jpa.repository.JpaRepository;

import com.blog.infrastructure.entity.Post;

public interface PostRepository extends JpaRepository<Post,Long> {

    
}
