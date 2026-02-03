package com.smile.onlinevoting.controller;

import com.smile.onlinevoting.dto.*;
import com.smile.onlinevoting.service.*;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@CrossOrigin
@RequestMapping("/rest/admin")
public class ElectionCommissionController {

    private final VoteService voteService;
    private final AdminService adminService;

    public ElectionCommissionController(VoteService voteService, AdminService adminService) {
        this.voteService = voteService;
        this.adminService = adminService;
    }


    @PostMapping("/login")
    public ResponseEntity<AdminLoginResponse> adminLogin(@RequestBody @Valid AdminLoginRequest adminLoginRequest){

        AdminLoginResponse adminLoginResponse=adminService.adminLogin(adminLoginRequest);
        return new ResponseEntity<>(adminLoginResponse, HttpStatus.ACCEPTED);
    }
    @PostMapping("/addCandidate")
    public ResponseEntity<AddCandidateResponse> addCandidate(@RequestHeader("token") String token,
                                          @RequestBody @Valid AddCandidateRequest addCandidateRequest){
        AddCandidateResponse addCandidateResponse=adminService.addCandidate(token,addCandidateRequest);
        return new ResponseEntity<>(addCandidateResponse,HttpStatus.CREATED);
    }
    @PatchMapping("/updateProfile/{candidateId}")
    public ResponseEntity<CandidateUpdateProfileResponse> updateProfile(@RequestHeader ("token") String token,
                                          @PathVariable Long candidateId,
                                          @RequestBody @Valid CandidateUpdateProfileRequest candidateProfileRequest  ){
        CandidateUpdateProfileResponse response=adminService.updateProfile(token,candidateId, candidateProfileRequest);
        return new ResponseEntity<>(response, HttpStatus.ACCEPTED);
    }
    @DeleteMapping("removeCandidate/{candidateId}")
    public ResponseEntity<DeleteCandidateResponse> deleteCandidate(@RequestHeader ("token") String token,
                                                                   @PathVariable Long candidateId){
        DeleteCandidateResponse deleteCandidateResponse=adminService.deleteCandidate(token, candidateId);
        return new ResponseEntity<>(deleteCandidateResponse,HttpStatus.OK);
    }
    @GetMapping("/getAllCandidates")
    public ResponseEntity<List<CandidateListResponse>> getAllCandidates(@RequestHeader ("token") String token){
        List<CandidateListResponse> response=adminService.getCandidateList(token);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    @GetMapping("/voteResult")
    public ResponseEntity<List<VoteResultResponse>> voteResult(@RequestHeader ("token") String token){
        List<VoteResultResponse> voteResultResponse=voteService.getVotes(token);
        return new ResponseEntity<>(voteResultResponse,HttpStatus.OK);
    }

}
