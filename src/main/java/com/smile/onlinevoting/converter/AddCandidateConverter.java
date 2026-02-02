package com.smile.onlinevoting.converter;

import com.smile.onlinevoting.dto.AddCandidateRequest;
import com.smile.onlinevoting.dto.AddCandidateResponse;
import com.smile.onlinevoting.entity.CandidateDetails;

public class AddCandidateConverter {

    public static CandidateDetails addCandidateDetails(AddCandidateRequest request) {

        CandidateDetails candidateDetails=new CandidateDetails();

        candidateDetails.setFirstname(request.getFirstname());
        candidateDetails.setLastname(request.getLastname());
        candidateDetails.setUsername(request.getUsername());
        candidateDetails.setPartyName(request.getPartyName());
        candidateDetails.setPartySymbol(request.getPartySymbol());
        candidateDetails.setGender(request.getGender());
        candidateDetails.setAge(request.getAge());

        return candidateDetails;
    }

    public static AddCandidateResponse addCandidateResponse() {

        AddCandidateResponse response=new AddCandidateResponse();
        response.setMessage("Candidate is added successfully.");
        return response;
    }
}
