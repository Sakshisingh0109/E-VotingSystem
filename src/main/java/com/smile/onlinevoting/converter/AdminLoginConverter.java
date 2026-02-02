package com.smile.onlinevoting.converter;

import com.smile.onlinevoting.dto.AdminLoginResponse;

public class AdminLoginConverter {

    public static AdminLoginResponse loginResponse(String token) {

        AdminLoginResponse response=new AdminLoginResponse();

        response.setMessage("You are logged in.");
        response.setToken(token);

        return response;
    }
}
