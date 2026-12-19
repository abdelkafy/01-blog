package com.blog.core.service.Auth;

import org.springframework.stereotype.Service;

import com.blog.infrastructure.entity.User;
import com.blog.infrastructure.repository.Auth.RegistrationRepository;
import com.blog.models.dto.in.Auth.RegistirationRequestDTO;
import org.springframework.security.crypto.password.PasswordEncoder;

@Service 
public class RegistrationService {
    private final RegistrationRepository registrationRepository;
    private final PasswordEncoder passwordEncoder;

    public RegistrationService(RegistrationRepository registrationRepository, PasswordEncoder passwordEncoder){
        this.registrationRepository=registrationRepository;
        this.passwordEncoder=passwordEncoder;
    }
    public void createUser(RegistirationRequestDTO registirationRequestDTO){
        if (validateInputs(registirationRequestDTO)) {
            if (registrationRepository.existsByUsername(registirationRequestDTO.username())
                    || registrationRepository.existsByEmail(registirationRequestDTO.email())) {
                throw new IllegalArgumentException("Username or email already exists");
            }
            User user = new User();
            user.setUsername(registirationRequestDTO.username());
            user.setPassword(passwordEncoder.encode(registirationRequestDTO.password()));
            user.setEmail(registirationRequestDTO.email());
            user.setFirstName(registirationRequestDTO.firstName());
            user.setLastName(registirationRequestDTO.lastName());
            user.setAbout(registirationRequestDTO.about());
            user.setDateOfBirth(registirationRequestDTO.dateOfBirth());
            if (registirationRequestDTO.avatar() != null) {
                user.setAvatarPath(registirationRequestDTO.avatar().getName());
            }
            registrationRepository.save(user);
        }else{
            throw new IllegalArgumentException("Passwords do not match");
        }
    }
    private boolean validateInputs(RegistirationRequestDTO user){
        if (!user.password().equals(user.confirmationPassword())){
            return false;
        }
        return true;
    }
}
