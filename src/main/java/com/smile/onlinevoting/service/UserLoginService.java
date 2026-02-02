package com.smile.onlinevoting.service;

import com.smile.onlinevoting.converter.UserLoginConverter;
import com.smile.onlinevoting.dto.UserLoginRequest;
import com.smile.onlinevoting.dto.UserLoginResponse;
import com.smile.onlinevoting.entity.UserDetails;
import com.smile.onlinevoting.repository.UserRepository;
import jakarta.validation.constraints.NotBlank;
import org.springframework.stereotype.Service;

import java.util.Base64;
import java.util.Date;

@Service
public class UserLoginService {

    private final UserRepository userRepository;
    private final EncodeDecodeService encodeDecodeService;

    public UserLoginService(UserRepository userRepository, EncodeDecodeService encodeDecodeService) {
        this.userRepository = userRepository;
        this.encodeDecodeService = encodeDecodeService;
    }

    public UserLoginResponse userLogin(UserLoginRequest userLoginRequest){

        UserDetails userDetails =userRepository.findByUsername(userLoginRequest.getUsername())
                .orElseThrow(()->new IllegalArgumentException("User not found."));

        String encodedPassword= Base64.getEncoder().encodeToString(userLoginRequest.getPassword().getBytes());
        if(!encodedPassword.equals(userDetails.getPassword())){
            throw new IllegalArgumentException("Invalid Password");
        }

        String token=encodeDecodeService.encodedToken(userDetails.getId());
        return UserLoginConverter.userLoginResponse(userDetails, token);
    }


}
