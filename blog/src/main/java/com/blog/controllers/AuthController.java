package com.blog.controllers;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
@RestController 
public class AuthController {
     @PostMapping("/login")
 public String login(@RequestBody String entity) {
     
     
     return entity;
 }
 @PostMapping("/register")
 public String register(@RequestBody String entity) {
     //TODO: process POST request
     
     return entity;
 }
 
}
