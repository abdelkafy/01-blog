package com.blog.infrastructure.entity;

import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table (name = "likes", uniqueConstraints = @UniqueConstraint(columnNames = {"postId", "userId"}))
public class PostLike {
    @Id
    @GeneratedValue (strategy =GenerationType.IDENTITY)
    private Long id;
    private Long postId;
    private UUID userId;
    public Long getId() {
        return id;
    }
    public Long getPostId() {
        return postId;
    }
    public UUID getUserId() {
        return userId;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public void setPostId(Long postId) {
        this.postId = postId;
    }
    public void setUserId(UUID userId) {
        this.userId = userId;
    }
}
