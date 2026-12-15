package com.blog.infrastructure.repository.Auth;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.blog.infrastructure.entity.User;

public interface RegistrationRepository extends JpaRepository<User,UUID> {
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
} 