package com.smile.onlinevoting.dto;

import com.smile.onlinevoting.entity.UserDetails;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Data;

@Data
public class CandidateUpdateProfileResponse {

    private Long id;
    private String firstname;
    private String lastname;
    private String username;
    private String partyName;
    private String partySymbol;
    private Integer age;
    private UserDetails.Gender gender;
}
