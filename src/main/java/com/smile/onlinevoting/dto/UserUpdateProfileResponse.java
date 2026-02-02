package com.smile.onlinevoting.dto;

import com.smile.onlinevoting.entity.UserDetails;
import lombok.Data;

import java.util.Date;

@Data
public class UserUpdateProfileResponse {

    private String id;
    private String username;
    private String firstname;
    private String lastname;
    private Integer age;
    private Date dob;
    private String email;
    private UserDetails.Gender gender;

}
