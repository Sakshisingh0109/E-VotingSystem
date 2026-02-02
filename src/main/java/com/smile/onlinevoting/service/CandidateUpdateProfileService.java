package com.smile.onlinevoting.service;

import com.smile.onlinevoting.converter.CandidateProfileConverter;
import com.smile.onlinevoting.dto.CandidateUpdateProfileRequest;
import com.smile.onlinevoting.dto.CandidateUpdateProfileResponse;
import com.smile.onlinevoting.entity.CandidateDetails;
import com.smile.onlinevoting.repository.CandidateRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

@Service
public class CandidateUpdateProfileService {

    private final CandidateRepository candidateRepository;
    private final EncodeDecodeService encodeDecodeService;

    public CandidateUpdateProfileService(CandidateRepository candidateRepository, EncodeDecodeService encodeDecodeService) {
        this.candidateRepository = candidateRepository;
        this.encodeDecodeService = encodeDecodeService;
    }

    public CandidateUpdateProfileResponse updateProfile(String token, Long candidateId, @Valid CandidateUpdateProfileRequest request) {

        encodeDecodeService.decodeAdminToken(token);

        CandidateDetails candidateDetails=candidateRepository.findById(candidateId)
                .orElseThrow(()-> new IllegalArgumentException("Candidate not found."));

        if(request.getFirstname()!=null){
            validate(request.getFirstname(),"First Name");
            candidateDetails.setFirstname(request.getFirstname());
        }
        if(request.getLastname()!=null){
            validate(request.getLastname(), "Last Name");
            candidateDetails.setLastname(request.getLastname());
        }
        if(request.getPartyName()!=null){
            validate(request.getPartyName(), "Party Name");
            candidateDetails.setPartyName(request.getPartyName());
        }
        if(request.getPartySymbol()!=null){
            validate(request.getPartySymbol(), "Party Symbol");
            candidateDetails.setPartySymbol(request.getPartySymbol());
        }
        candidateRepository.save(candidateDetails);
        return CandidateProfileConverter.updateCandidateProfile(candidateDetails);

    }

    private void validate(String candidateDetails, String name) {
        if (candidateDetails==null || candidateDetails.isBlank()){
            throw new IllegalArgumentException(name+ " cannot be empty");
        }
    }

}
