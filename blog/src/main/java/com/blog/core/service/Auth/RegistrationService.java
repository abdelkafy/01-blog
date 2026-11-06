package com.blog.core.service.Auth;

import com.blog.infrastructure.entity.User;
import com.blog.infrastructure.repository.Auth.RegistrationRepository;
import com.blog.models.Auth.UserRegistirationRequestDTO;

public class RegistrationService {
    RegistrationRepository registrationRepository;
    public RegistrationService(RegistrationRepository registrationRepository){
        this.registrationRepository=registrationRepository;
    }
    public void createUser(UserRegistirationRequestDTO registirationRequestDTO){
        if (validateInputs(registirationRequestDTO)) {
            User user = new User();
            user.setUsername(registirationRequestDTO.username());
            user.setPassword(registirationRequestDTO.password());
            user.setEmail(registirationRequestDTO.email());
            user.setFirstName(registirationRequestDTO.firstName());
            user.setLastName(registirationRequestDTO.lastName());
            user.setAbout(registirationRequestDTO.about());
            user.setDateOfBirth(registirationRequestDTO.dateOfBirth());
            user.setAvatarPath(registirationRequestDTO.avatar().getName());
            registrationRepository.save(user);
        }else{
            throw null;
        }
    }
    private boolean validateInputs(UserRegistirationRequestDTO user){
        if (user.password()!=user.confirmationPassword()){
            return false;
        }
        return true;
    }
}
