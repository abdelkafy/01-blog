package com.blog.infrastructure.entity;

import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity 
@Table (name="posts") 
public class Post {
    @Id 
    @GeneratedValue (strategy =GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String content;
    private String imagePath;
    private UUID authorId;
    private String authorName;
    public UUID getAuthorId() {
        return authorId;
    }
    public String getAuthorName() {
        return authorName;
    }
    public String getContent() {
        return content;
    }
    public Long getId() {
        return id;
    }
    public String getImagePath() {
        return imagePath;
    }
    public String getTitle() {
        return title;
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
    public void setTitle(String title) {
        this.title = title;
    }
}
