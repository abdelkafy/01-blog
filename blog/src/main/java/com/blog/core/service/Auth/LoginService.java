package com.blog.core.service.Auth;

import com.blog.security.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.blog.models.dto.in.Auth.LoginRequestDTO;

@Service 
public class LoginService {
     private final AuthenticationManager authenticationManager;
     private final JwtService jwtService;

     public LoginService(AuthenticationManager authenticationManager, JwtService jwtService) {
         this.authenticationManager = authenticationManager;
         this.jwtService = jwtService;
     }

     public String loginUser(LoginRequestDTO loginRequestDTO) {
         Authentication authentication = authenticationManager.authenticate(
                 new UsernamePasswordAuthenticationToken(
                         loginRequestDTO.user(),
                         loginRequestDTO.password()));
         return jwtService.generateToken(
        (UserDetails) authentication.getPrincipal()
        );
    }
}
