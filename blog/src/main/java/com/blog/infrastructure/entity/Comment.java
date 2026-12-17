package com.blog.infrastructure.entity;

import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table (name = "comments")
public class Comment {
    @Id
    @GeneratedValue (strategy =GenerationType.IDENTITY)
    private Long id;
    private Long postId;
    private UUID authorId;
    private String authorName;
    private String content;
    private String imagePath;
    public UUID getAuthorId() {
        return authorId;
    }
    public String getAuthorName() {
        return authorName;
    }
    public String getContent() {
        return content;
    }
    public String getImagePath() {
        return imagePath;
    }
    public Long getId() {
        return id;
    }
    public Long getPostId() {
        return postId;
    }
    public void setAuthorId(UUID authorId) {
        this.authorId = authorId;
    }
    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }
    public void setContent(String content) {
        this.content = content;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }
    public void setPostId(Long postId) {
        this.postId = postId;
    }
}
