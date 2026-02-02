package com.smile.onlinevoting.service;

import com.smile.onlinevoting.converter.UserDetailsConverter;
import com.smile.onlinevoting.converter.UserLoginConverter;
import com.smile.onlinevoting.converter.UserProfileConverter;
import com.smile.onlinevoting.dto.*;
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


    public UserSignUpResponse saveUserDetails(UserSignUpRequest userSignUpRequest){
        // covert req to entity then save details to DB through repository then return response

        // uniqueness on username
        // gneder fix
        // handle blank
        // email regex validation
        // validation on date
        // handle age

        //email handling if duplicate exists
        boolean isRegistered=userRepository.existsByEmail(userSignUpRequest.getEmail());
        if(isRegistered){
            throw new IllegalArgumentException("User is already registered with this email.");
        }

        //username handling if duplicate exists
        boolean alreadyRegistered=userRepository.existsByUsername(userSignUpRequest.getUsername());
        if(alreadyRegistered){
            throw new IllegalArgumentException("User is already registered with this username.");
        }

        //age handling if less than 18
        int userAge= userSignUpRequest.getAge();
        if(userAge<18){
            throw new IllegalArgumentException("Your age should be above than 18.");
        }

        //String str=

        UserDetails userDetails= UserDetailsConverter.getUserDetails(userSignUpRequest);

        userDetails=userRepository.save(userDetails);

        UserSignUpResponse userSignUpResponse=UserDetailsConverter.getUserDetailsResponse(userDetails);
        return userSignUpResponse;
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
