package com.blog.core.mappers.Posts;

import org.springframework.stereotype.Component;

import com.blog.infrastructure.entity.User;

@Component 
public class RegistirationMapper {
    public User toEntity(){
        return new User();
    }
}
