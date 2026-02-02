package com.smile.onlinevoting.service;


import com.smile.onlinevoting.converter.UserProfileConverter;
import com.smile.onlinevoting.dto.UserProfileResponse;
import com.smile.onlinevoting.dto.UserUpdateProfileRequest;
import com.smile.onlinevoting.dto.UserUpdateProfileResponse;
import com.smile.onlinevoting.entity.UserDetails;
import com.smile.onlinevoting.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Base64;

@Service
public class UserUpdateProfileService {

    private final UserRepository userRepository;
    private final EncodeDecodeService encodeDecodeService;

    public UserUpdateProfileService(UserRepository userRepository, EncodeDecodeService encodeDecodeService) {
        this.userRepository = userRepository;
        this.encodeDecodeService = encodeDecodeService;
    }

    public UserProfileResponse userUpdateProfile(String token, UserUpdateProfileRequest updateRequest) {

        UserDetails userDetails=encodeDecodeService.decodedToken(token);

        if(updateRequest.getUsername()!=null ){
            if(userRepository.existsByUsername(updateRequest.getUsername())){
                throw new IllegalArgumentException("This username has already taken");
            }
            validate(updateRequest.getUsername(),"Username");
            userDetails.setUsername(updateRequest.getUsername());
        }
        if(updateRequest.getFirstname()!=null){
            validate(updateRequest.getFirstname(),"Firstname");
            userDetails.setFirstname(updateRequest.getFirstname());
        }
        if(updateRequest.getLastname()!=null){
            validate(updateRequest.getLastname(),"Lastname");
            userDetails.setLastname(updateRequest.getLastname());
        }
        if(updateRequest.getPassword()!=null){
            validate(updateRequest.getPassword(), "Password");
            userDetails.setPassword(Base64.getEncoder().encodeToString(updateRequest.getPassword().getBytes()));
        }

        if(updateRequest.getEmail()!=null ){
            if(userRepository.existsByEmail(updateRequest.getEmail())){
                throw new IllegalArgumentException("This email is already registered");
            }
            validate(updateRequest.getEmail(), "Email");
            userDetails.setEmail(updateRequest.getEmail());
        }

        userRepository.save(userDetails);
        UserProfileResponse updateResponse= UserProfileConverter.getUserProfile(userDetails);
        return updateResponse;

    }

    private void validate(String userDetails, String name) {
        if(userDetails==null || userDetails.isBlank()){
            throw new IllegalArgumentException(name + " field can not be null");
        }
    }


}
