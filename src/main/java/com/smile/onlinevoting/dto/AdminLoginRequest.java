package com.smile.onlinevoting.dto;

import lombok.Data;

@Data
public class AdminLoginRequest {

    private String username;
    private String password;
}
