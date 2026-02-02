package com.smile.onlinevoting.service;

import com.smile.onlinevoting.converter.UserProfileConverter;
import com.smile.onlinevoting.dto.UserProfileResponse;
import com.smile.onlinevoting.entity.UserDetails;
import com.smile.onlinevoting.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.Base64;

@Service
public class UserProfileService {

    private  final UserRepository userRepository;
    private final EncodeDecodeService encodeDecodeService;

    public UserProfileService(UserRepository userRepository, EncodeDecodeService encodeDecodeService) {
        this.userRepository = userRepository;
        this.encodeDecodeService = encodeDecodeService;
    }

    public UserProfileResponse getUserProfile(String token){

//        String decodedToken= new String(Base64.getDecoder().decode(token));
//        String[] arr =decodedToken.split("_");
//        Long userId= Long.valueOf((arr[0]));

        UserDetails userDetails=encodeDecodeService.decodedToken(token);

//        UserDetails userDetails=userRepository.findById(userId)
//                .orElseThrow(()-> new IllegalArgumentException("User not found"));

        // Long userId=userDetails.getId();

        UserProfileResponse userProfileResponse=UserProfileConverter.getUserProfile(userDetails);
        return userProfileResponse;
    }

//    public UserProfileResponse getUserProfile(String userName) {
//
//        UserDetails userDetails=userRepository.findByUsername(userName)
//                .orElseThrow(()->new IllegalArgumentException("User not found"));
//
//        UserProfileResponse userProfileResponse=UserProfileConverter.getUserProfile(userDetails);
//        return userProfileResponse;
//
//    }

}
