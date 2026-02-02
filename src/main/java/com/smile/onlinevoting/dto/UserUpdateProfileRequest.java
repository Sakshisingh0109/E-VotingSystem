package com.smile.onlinevoting.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UserUpdateProfileRequest {


    private String username;
    private String firstname;
    private String lastname;
    private String email;
    private String password;


}
