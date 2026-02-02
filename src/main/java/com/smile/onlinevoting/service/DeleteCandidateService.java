package com.smile.onlinevoting.service;

import com.smile.onlinevoting.converter.DeleteCandidateConverter;
import com.smile.onlinevoting.dto.DeleteCandidateResponse;
import com.smile.onlinevoting.entity.CandidateDetails;
import com.smile.onlinevoting.repository.CandidateRepository;
import org.springframework.stereotype.Service;

@Service
public class DeleteCandidateService {

    private final CandidateRepository candidateRepository;
    private final EncodeDecodeService encodeDecodeService;

    public DeleteCandidateService(CandidateRepository candidateRepository, EncodeDecodeService encodeDecodeService) {
        this.candidateRepository = candidateRepository;
        this.encodeDecodeService = encodeDecodeService;
    }

    public DeleteCandidateResponse deleteCandidate(String token, Long candidateId) {

        encodeDecodeService.decodeAdminToken(token);

        CandidateDetails candidate=candidateRepository.findById(candidateId)
                .orElseThrow(()->new IllegalArgumentException("Candidate not exists."));

        candidateRepository.delete(candidate);
        return DeleteCandidateConverter.deleteCandidate();


    }
}
