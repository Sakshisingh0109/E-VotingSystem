package com.smile.onlinevoting.controller;

import com.smile.onlinevoting.dto.*;
import com.smile.onlinevoting.service.*;
import jakarta.validation.Valid;
import org.springframework.http.HttpRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@CrossOrigin
@RequestMapping("/rest/admin")
public class ElectionCommissionController {

    private final AdminLoginService adminLoginService;
    private final CandidateUpdateProfileService candidateUpdateProfileService;
    private final AddCandidateService addCandidateService;
    private final CandidateListService candidateListService;
    private final AdminCandidateListService adminCandidateListService;
    private final DeleteCandidateService deleteCandidateService;
    private final VoteResultService voteResultService;

    public ElectionCommissionController(AdminLoginService adminLoginService, CandidateUpdateProfileService candidateUpdateProfileService, AddCandidateService addCandidateService, CandidateListService candidateListService, AdminCandidateListService adminCandidateListService, DeleteCandidateService deleteCandidateService, VoteResultService voteResultService) {
        this.adminLoginService = adminLoginService;
        this.candidateUpdateProfileService = candidateUpdateProfileService;
        this.addCandidateService = addCandidateService;
        this.candidateListService = candidateListService;
        this.adminCandidateListService = adminCandidateListService;
        this.deleteCandidateService = deleteCandidateService;
        this.voteResultService = voteResultService;
    }

    @PostMapping("/login")
    public ResponseEntity<AdminLoginResponse> adminLogin(@RequestBody @Valid AdminLoginRequest adminLoginRequest){

        AdminLoginResponse adminLoginResponse=adminLoginService.adminLogin(adminLoginRequest);
        return new ResponseEntity<>(adminLoginResponse, HttpStatus.ACCEPTED);
    }
    @PostMapping("/addCandidate")
    public ResponseEntity<AddCandidateResponse> addCandidate(@RequestHeader("token") String token,
                                          @RequestBody @Valid AddCandidateRequest addCandidateRequest){
        AddCandidateResponse addCandidateResponse=addCandidateService.addCandidate(token,addCandidateRequest);
        return new ResponseEntity<>(addCandidateResponse,HttpStatus.CREATED);
    }
    @PatchMapping("/updateProfile/{candidateId}")
    public ResponseEntity<CandidateUpdateProfileResponse> updateProfile(@RequestHeader ("token") String token,
                                          @PathVariable Long candidateId,
                                          @RequestBody @Valid CandidateUpdateProfileRequest candidateProfileRequest  ){
        CandidateUpdateProfileResponse response=candidateUpdateProfileService.updateProfile(token,candidateId, candidateProfileRequest);
        return new ResponseEntity<>(response, HttpStatus.ACCEPTED);
    }
    @GetMapping("/getAllCandidates")
    public ResponseEntity<List<CandidateListResponse>> getAllCandidates(@RequestHeader ("token") String token){
        List<CandidateListResponse> response=adminCandidateListService.getCandidateList(token);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    @DeleteMapping("removeCandidate/{candidateId}")
    public ResponseEntity<DeleteCandidateResponse> deleteCandidate(@RequestHeader ("token") String token,
                                                                   @PathVariable Long candidateId){
        DeleteCandidateResponse deleteCandidateResponse=deleteCandidateService.deleteCandidate(token, candidateId);
        return new ResponseEntity<>(deleteCandidateResponse,HttpStatus.OK);
    }
    @GetMapping("/voteResult")
    public ResponseEntity<List<VoteResultResponse>> voteResult(@RequestHeader ("token") String token){
        List<VoteResultResponse> voteResultResponse=voteResultService.getVotes(token);
        return new ResponseEntity<>(voteResultResponse,HttpStatus.OK);
    }


    @GetMapping("/voteResult")
    public ResponseEntity<List<VoteResultResponse>> demo(){
        List<VoteResultResponse> voteResultResponse=voteResultService.getVotes();
        return new ResponseEntity<>(voteResultResponse,HttpStatus.OK);
    }


}
