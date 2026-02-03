package com.smile.onlinevoting.converter;


import com.smile.onlinevoting.dto.UserProfileResponse;
import com.smile.onlinevoting.entity.UserDetails;

public class UserProfileConverter {

    public static UserProfileResponse getUserProfile(UserDetails userDetails) {

        UserProfileResponse userProfileResponse=new UserProfileResponse();

        userProfileResponse.setId(userDetails.getId());
        userProfileResponse.setUsername(userDetails.getUsername());
        userProfileResponse.setFirstname(userDetails.getFirstname());
        userProfileResponse.setLastname(userDetails.getLastname());
        userProfileResponse.setAge(userDetails.getAge());
        userProfileResponse.setDob(userDetails.getDob());
        userProfileResponse.setEmail(userDetails.getEmail());
        userProfileResponse.setGender(userDetails.getGender());

        return userProfileResponse;

    }


}
