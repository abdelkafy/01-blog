package com.blog.controllers;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.blog.core.service.Auth.LoginService;
import com.blog.core.service.Auth.RegistrationService;
import com.blog.models.dto.in.Auth.LoginRequestDTO;
import com.blog.models.dto.in.Auth.RegistirationRequestDTO;

@RestController 
public class AuthController {
   private RegistrationService registrationService;
   private LoginService loginService;
    public AuthController(RegistrationService registrationService,LoginService loginService){
        this.loginService=loginService;
        this.registrationService=registrationService;
    }
    @PostMapping("/login")
 public String login(@RequestBody LoginRequestDTO loginRequestDTO) {
     loginService.loginUser(loginRequestDTO);
     return null;
 }
 @PostMapping("/register")
 public String register(@RequestBody RegistirationRequestDTO registirationRequestDTO) {
     registrationService.createUser(registirationRequestDTO);
     return null;
 }
 
}
