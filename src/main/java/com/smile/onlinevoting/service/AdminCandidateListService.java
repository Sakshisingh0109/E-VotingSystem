package com.smile.onlinevoting.service;

import com.smile.onlinevoting.converter.CandidateListConverter;
import com.smile.onlinevoting.dto.CandidateListResponse;
import com.smile.onlinevoting.entity.CandidateDetails;
import com.smile.onlinevoting.repository.CandidateRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminCandidateListService {

    private final EncodeDecodeService encodeDecodeService;
    private final CandidateRepository candidateRepository;

    public AdminCandidateListService(EncodeDecodeService encodeDecodeService, CandidateRepository candidateRepository) {
        this.encodeDecodeService = encodeDecodeService;
        this.candidateRepository = candidateRepository;
    }

    public List<CandidateListResponse> getCandidateList(String token) {

        encodeDecodeService.decodeAdminToken(token);

        List<CandidateDetails> candidateDetails=candidateRepository.findAll();
        return CandidateListConverter.getCandidatesList(candidateDetails);


    }
}
