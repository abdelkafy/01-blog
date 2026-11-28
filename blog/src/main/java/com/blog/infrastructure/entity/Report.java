package com.blog.infrastructure.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity 
@Table (name="reports")
public class Report {
    @Id 
    private Long id;
    private String type;
    private String content;
    public void setContent(String content) {
        this.content = content;
    }
    public void setType(String type) {
        this.type = type;
    }
}
