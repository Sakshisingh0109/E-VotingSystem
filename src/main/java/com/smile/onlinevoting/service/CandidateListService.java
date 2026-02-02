package com.smile.onlinevoting.service;

import com.smile.onlinevoting.converter.CandidateListConverter;
import com.smile.onlinevoting.dto.CandidateListResponse;
import com.smile.onlinevoting.entity.CandidateDetails;
import com.smile.onlinevoting.repository.CandidateRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CandidateListService {

    public final CandidateRepository candidateRepository;
    public final EncodeDecodeService encodeDecodeService;

    public CandidateListService(CandidateRepository candidateRepository, EncodeDecodeService encodeDecodeService) {
        this.candidateRepository = candidateRepository;
        this.encodeDecodeService = encodeDecodeService;
    }

    public List<CandidateListResponse> getCandidateList(String token) {

        encodeDecodeService.decodedToken(token);

        List<CandidateDetails> candidateDetails=candidateRepository.findAll();
        List<CandidateListResponse> candidatesListResponse= CandidateListConverter.getCandidatesList(candidateDetails);
        return candidatesListResponse;
    }
}
