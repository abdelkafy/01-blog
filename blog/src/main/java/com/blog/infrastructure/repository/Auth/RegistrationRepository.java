package com.blog.infrastructure.repository.Auth;

import org.springframework.data.jpa.repository.JpaRepository;

import com.blog.infrastructure.entity.User;

public interface RegistrationRepository extends JpaRepository<User,Long> {
    
    
} 