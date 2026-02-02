package com.smile.onlinevoting.dto;

import com.smile.onlinevoting.entity.UserDetails;
import lombok.Data;

@Data
public class AddCandidateRequest {

    private String firstname;
    private String lastname;
    private String username;
    private String partyName;
    private String partySymbol;
    private Integer age;
    private UserDetails.Gender gender;



}
