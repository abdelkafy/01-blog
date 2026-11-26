package com.blog.infrastructure.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity 
@Table (name = "comments")
public class Comment {
    @Id 
    private Long id;
    private Long postId;
    private Long authorId;
    private String content;
    public void setContent(String content) {
        this.content = content;
    }
    public void setAuthorId(Long authorId) {
        this.authorId = authorId;
    }
    public void setPostId(Long postId) {
        this.postId = postId;
    }
}
