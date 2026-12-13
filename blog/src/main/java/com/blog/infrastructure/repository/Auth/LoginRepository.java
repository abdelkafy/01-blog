package com.blog.infrastructure.repository.Auth;

import org.springframework.data.jpa.repository.JpaRepository;

import com.blog.infrastructure.entity.User;
import java.util.Optional;

public interface LoginRepository extends JpaRepository<User,Long>{
    Optional<User> findByUsername(String username);
    Optional<User> findByEmail(String email);
}
