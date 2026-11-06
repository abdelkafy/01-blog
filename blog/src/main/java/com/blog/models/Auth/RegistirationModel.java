package com.blog.models.Auth;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
public record RegistirationModel(
   @NotBlank(message = "Username is required")
    @Pattern(
        regexp = "^[a-zA-Z0-9_-]{3,20}$", 
        message = "Username must be 3-20 characters long and can only contain letters, numbers, underscores, and hyphens"
    )
    String username,
//i must check email lentgh later
    @NotBlank(message = "Email is required")
    @Pattern(
        regexp = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$", 
        message = "Invalid email format"
    )
    String email,
//i must check password regexp later

    @NotBlank(message = "Password is required")
    @Pattern(
        regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=!]).{8,}$", 
        message = "Password must be at least 8 characters and include 1 uppercase letter, 1 lowercase letter, 1 number, and 1 special character"
    )
    String password
    
    ,
    String confirmationPassword
    ,String firstName,String lastName,String dateOfBirth,String avatar,String about) {
    
}
