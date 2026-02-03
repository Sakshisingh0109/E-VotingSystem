package com.smile.onlinevoting.service;

import com.smile.onlinevoting.converter.VoteConverter;
import com.smile.onlinevoting.dto.VoteRequest;
import com.smile.onlinevoting.dto.VoteResponse;
import com.smile.onlinevoting.dto.VoteResultResponse;
import com.smile.onlinevoting.entity.UserDetails;
import com.smile.onlinevoting.entity.VoteDetails;
import com.smile.onlinevoting.repository.CandidateRepository;
import com.smile.onlinevoting.repository.VoteRepository;
import com.smile.onlinevoting.util.DateTimeUtils;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VoteService {

    private final VoteRepository voteRepository;
    private final EncodeDecodeService encodeDecodeService;
    private final CandidateRepository candidateRepository;

    public VoteService(VoteRepository voteRepository, EncodeDecodeService encodeDecodeService, CandidateRepository candidateRepository) {
        this.voteRepository = voteRepository;
        this.encodeDecodeService = encodeDecodeService;
        this.candidateRepository = candidateRepository;
    }


    public VoteResponse voteCandidate(String token, VoteRequest voteRequest) {

        UserDetails userDetails=encodeDecodeService.decodedToken(token);

        if(voteRepository.existsByVoterId(userDetails.getId())){
            throw new IllegalArgumentException("You have already voted.");
        }


        boolean candidateExists=candidateRepository.existsById(voteRequest.getCandidateId());
        if(!candidateExists){
            throw new IllegalArgumentException("This candidate does not exists.");
        }

        VoteDetails vote=new VoteDetails();
        vote.setVoterId(userDetails.getId());
        vote.setCandidateId(voteRequest.getCandidateId());
        vote.setVotedAt(DateTimeUtils.getCurrentDate());

        voteRepository.save(vote);
        VoteResponse voteResponse= VoteConverter.voteCandidate();
        return voteResponse;
    }

    public List<VoteResultResponse> getVotes(String token) {

        encodeDecodeService.decodeAdminToken(token);

        List<VoteResultResponse> response=voteRepository.countVotes();
        return response;

    }


}
