package com.smile.onlinevoting.service;

import com.smile.onlinevoting.converter.UserDetailsConverter;
import com.smile.onlinevoting.dto.UserSignUpRequest;
import com.smile.onlinevoting.dto.UserSignUpResponse;
import com.smile.onlinevoting.entity.UserDetails;
import com.smile.onlinevoting.repository.UserRepository;
import org.springframework.stereotype.Service;



@Service
public class UserSignUpService {

    private final UserRepository userRepository;

    public UserSignUpService(UserRepository userRepository) {
        this.userRepository = userRepository;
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
}
