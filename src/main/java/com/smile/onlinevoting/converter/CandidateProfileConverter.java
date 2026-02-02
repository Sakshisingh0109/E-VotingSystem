package com.smile.onlinevoting.converter;

import com.smile.onlinevoting.dto.CandidateUpdateProfileResponse;
import com.smile.onlinevoting.entity.CandidateDetails;

public class CandidateProfileConverter {

    public static CandidateUpdateProfileResponse updateCandidateProfile(CandidateDetails candidateDetails) {

        CandidateUpdateProfileResponse response=new CandidateUpdateProfileResponse();

        response.setId(candidateDetails.getId());
        response.setFirstname(candidateDetails.getFirstname());
        response.setUsername(candidateDetails.getUsername());
        response.setLastname(candidateDetails.getLastname());
        response.setPartyName(candidateDetails.getPartyName());
        response.setPartySymbol(candidateDetails.getPartySymbol());
        response.setAge(candidateDetails.getAge());
        response.setGender(candidateDetails.getGender());

        return response;
    }
}
