package com.smile.onlinevoting.service;

import com.smile.onlinevoting.dto.VoteResultResponse;
import com.smile.onlinevoting.entity.AdminDetails;
import com.smile.onlinevoting.repository.VoteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VoteResultService {

    private final EncodeDecodeService encodeDecodeService;
    private final VoteRepository voteRepository;

    public VoteResultService(EncodeDecodeService encodeDecodeService, VoteRepository voteRepository) {
        this.encodeDecodeService = encodeDecodeService;
        this.voteRepository = voteRepository;
    }

    public List<VoteResultResponse> getVotes(String token) {

        encodeDecodeService.decodeAdminToken(token);

        List<VoteResultResponse> response=voteRepository.countVotes();
        return response;

    }

}
