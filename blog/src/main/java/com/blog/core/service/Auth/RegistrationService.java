package com.blog.core.service.Auth;

import com.blog.infrastructure.repository.Auth.RegistrationRepository;
import com.blog.models.Auth.RegistirationModel;

public class RegistrationService {
    RegistrationRepository registrationRepository;
    public RegistrationService(RegistrationRepository registrationRepository){
        this.registrationRepository=registrationRepository;
    }
    public void createUser(RegistirationModel user){
        if (validateInputs(user)) {
            registrationRepository.addUser();
        }else{
            throw null;
        }
    }
    private boolean validateInputs(RegistirationModel user){
        if (user.password()!=user.confirmationPassword()){
            return false;
        }
        return true;
    }
}
