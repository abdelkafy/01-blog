package com.blog.controllers;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.blog.core.service.Auth.RegistrationService;
import com.blog.models.Auth.LoginModel;
import com.blog.models.Auth.RegistirationModel;

@RestController 
public class AuthController {
    RegistrationService registrationService;
    public AuthController(RegistrationService registrationService){
        this.registrationService=registrationService;
    }
    @PostMapping("/login")
 public String login(@RequestBody LoginModel loginData) {
     //TODO: process Login request
     
     return null;
 }
 @PostMapping("/register")
 public String register(@RequestBody RegistirationModel RegisterData) {
     //TODO: process register request
     
     return null;
 }
 
}
