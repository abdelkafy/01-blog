package com.blog.infrastructure.repository.Posts;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.blog.infrastructure.entity.Post;

public interface PostRepository extends JpaRepository<Post,Long> {

    List<Post> findTop10ByOrderByIdDesc();

    List<Post> findTop10ByIdLessThanOrderByIdDesc(Long lastId);
}
