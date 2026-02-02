package com.smile.onlinevoting.converter;

import com.smile.onlinevoting.dto.UserLoginResponse;
import com.smile.onlinevoting.entity.UserDetails;
import jakarta.validation.constraints.NotBlank;

import java.util.Base64;
import java.util.Date;

public class UserLoginConverter {


//    private static String getToken(@NotNull Long id) {
//
//        String  token= id + "_" + new Date().getTime();
//        return Base64.getEncoder().encodeToString(token.getBytes());
//        //return  token;
//    }

    public static UserLoginResponse userLoginResponse(UserDetails userDetails, String token) {

        UserLoginResponse userLoginResponse= new UserLoginResponse();

        userLoginResponse.setMessage("User logged in.");

       // String token=getToken(userDetails.getId());
        userLoginResponse.setToken(token);

        return userLoginResponse;

    }
}
