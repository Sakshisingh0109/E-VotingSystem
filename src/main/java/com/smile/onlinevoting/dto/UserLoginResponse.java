package com.smile.onlinevoting.dto;

import lombok.Data;

@Data
public class UserLoginResponse {

    private String token;
    private String message;

}
