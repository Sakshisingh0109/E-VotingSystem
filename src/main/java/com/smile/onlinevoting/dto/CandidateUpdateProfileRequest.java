package com.smile.onlinevoting.dto;

import lombok.Data;

@Data
public class CandidateUpdateProfileRequest {

    private String firstname;
    private String lastname;
    private String partyName;
    private String partySymbol;

}
