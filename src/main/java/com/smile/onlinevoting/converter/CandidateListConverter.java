package com.smile.onlinevoting.converter;

import com.smile.onlinevoting.dto.CandidateListResponse;
import com.smile.onlinevoting.entity.CandidateDetails;

import java.util.ArrayList;
import java.util.List;

public class CandidateListConverter {

    public static List<CandidateListResponse> getCandidatesList(List<CandidateDetails> candidateDetailsList){

        List<CandidateListResponse> responseList=new ArrayList<>();

        for(CandidateDetails candidate: candidateDetailsList){

            CandidateListResponse response=new CandidateListResponse();

            response.setId(candidate.getId());
            response.setFirstname(candidate.getFirstname());
            response.setLastname(candidate.getLastname());
            response.setUsername(candidate.getUsername());
            response.setCandidatePartyName(candidate.getPartyName());
            response.setCandidatePartySymbol(candidate.getPartySymbol());
            response.setGender(candidate.getGender());

            responseList.add(response);
        }

        return responseList;


    }
}
