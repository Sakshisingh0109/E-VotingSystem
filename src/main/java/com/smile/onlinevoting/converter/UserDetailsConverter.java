package com.smile.onlinevoting.converter;


import com.smile.onlinevoting.dto.UserSignUpRequest;
import com.smile.onlinevoting.dto.UserSignUpResponse;
import com.smile.onlinevoting.entity.UserDetails;

import java.util.Base64;

public class UserDetailsConverter {

    public static UserDetails getUserDetails(UserSignUpRequest userSignUpRequest) {

        UserDetails userDetail=new UserDetails();

        userDetail.setFirstname(userSignUpRequest.getFirstname());
        userDetail.setLastname(userSignUpRequest.getLastname());
        userDetail.setUsername(userSignUpRequest.getUsername());
        userDetail.setPassword(Base64.getEncoder().encodeToString(userSignUpRequest.getPassword().getBytes()));
        userDetail.setAge(userSignUpRequest.getAge());
        userDetail.setDob(userSignUpRequest.getDob());
        userDetail.setEmail(userSignUpRequest.getEmail());
        userDetail.setGender(userSignUpRequest.getGender());

        return userDetail;

    }

    public static UserSignUpResponse getUserDetailsResponse(UserDetails userDetails) {

        UserSignUpResponse userSignUpResponse=new UserSignUpResponse();

        userSignUpResponse.setMessage("Successfully registered!");
        return userSignUpResponse;

    }
}
