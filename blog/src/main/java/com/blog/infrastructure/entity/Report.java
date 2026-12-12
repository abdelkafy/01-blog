package com.blog.infrastructure.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity 
public class Report {
    @Id 
    private Long id;
    private Long authorId;
    private String content;
    public void setContent(String content) {
        this.content = content;
    }
}
