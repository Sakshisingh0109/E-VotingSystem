package com.smile.onlinevoting.dto;

import com.smile.onlinevoting.entity.UserDetails;
import lombok.Data;

@Data
public class CandidateListResponse {

    private Long id;
    private String firstname;
    private String lastname;
    private String username;
    private String candidatePartyName;
    private String candidatePartySymbol;
    private UserDetails.Gender gender;



}
