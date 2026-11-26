package com.blog.controllers;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;



@RestController 
@RequestMapping("/api/users/")

public class UserController {
    @GetMapping
    public String getAllUsers() {
        return new String();
    }
    @GetMapping("/{id}")
public String getUserById(@PathVariable long id) {
    return new String();
}

 
}
