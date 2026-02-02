package com.smile.onlinevoting.service;

import com.smile.onlinevoting.converter.AddCandidateConverter;
import com.smile.onlinevoting.dto.AddCandidateRequest;
import com.smile.onlinevoting.dto.AddCandidateResponse;
import com.smile.onlinevoting.entity.CandidateDetails;
import com.smile.onlinevoting.repository.CandidateRepository;
import org.springframework.stereotype.Service;

@Service
public class AddCandidateService {

    private final CandidateRepository candidateRepository;
    private final EncodeDecodeService encodeDecodeService;

    public AddCandidateService(CandidateRepository candidateRepository, EncodeDecodeService encodeDecodeService) {
        this.candidateRepository = candidateRepository;
        this.encodeDecodeService = encodeDecodeService;
    }

    public AddCandidateResponse addCandidate(String token, AddCandidateRequest request) {

        encodeDecodeService.decodeAdminToken(token);

        boolean alreadyRegistered=candidateRepository.existsByUsername(request.getUsername());
        if(alreadyRegistered){
            throw new IllegalArgumentException("Candidate is already registered");
        }

        if(request.getAge()<21){
            throw new IllegalArgumentException("Candidate age cannot be less than 18.");
        }

        CandidateDetails candidateDetails=AddCandidateConverter.addCandidateDetails(request);
        candidateRepository.save(candidateDetails);
        return AddCandidateConverter.addCandidateResponse();
    }
}
