package com.smile.onlinevoting.controller;

import com.smile.onlinevoting.dto.*;
import com.smile.onlinevoting.service.*;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rest/user")
@CrossOrigin
public class UserController {
    private final UserSignUpService userSignUpService;
    private final UserLoginService userLoginService;
    private final UserProfileService userProfileService;
    private final UserUpdateProfileService userUpdateProfileService;
    private final CandidateListService candidateListService;
    private final VoteService voteService;

    public UserController(UserSignUpService userSignUpService, UserLoginService userLoginService, UserProfileService userProfileService, UserUpdateProfileService userUpdateProfileService, CandidateListService candidateListService, VoteService voteService) {
        this.userSignUpService = userSignUpService;
        this.userLoginService = userLoginService;
        this.userProfileService = userProfileService;
        this.userUpdateProfileService = userUpdateProfileService;
        this.candidateListService = candidateListService;
        this.voteService = voteService;
    }

    @PostMapping("/signup")
    public ResponseEntity<UserSignUpResponse> saveUserDetails(@RequestBody @Valid UserSignUpRequest userSignUpRequest) {

        UserSignUpResponse userSignUpResponse= userSignUpService.saveUserDetails(userSignUpRequest);
        return new ResponseEntity<>(userSignUpResponse, HttpStatus.CREATED);
    }
    @PostMapping("/login")
    public ResponseEntity<UserLoginResponse> userLogin(@RequestBody @Valid UserLoginRequest userLoginRequest){

        UserLoginResponse userLoginResponse=userLoginService.userLogin(userLoginRequest);
        return new ResponseEntity<>(userLoginResponse, HttpStatus.ACCEPTED) ;
    }
    @GetMapping("/getProfile")
    public ResponseEntity<UserProfileResponse> getProfile(@RequestHeader("token")  String token){

        UserProfileResponse userProfileResponse =userProfileService.getUserProfile(token);
        return new ResponseEntity<>(userProfileResponse, HttpStatus.OK);
    }
    @PatchMapping("/updateProfile")
    public ResponseEntity<UserProfileResponse> updateProfile(@RequestHeader("token") String token, @RequestBody UserUpdateProfileRequest userUpdateProfileRequest){
        UserProfileResponse updateProfile=userUpdateProfileService.userUpdateProfile(token, userUpdateProfileRequest);
        return new ResponseEntity<>(updateProfile, HttpStatus.ACCEPTED);
    }
    @GetMapping("/getCandidatesList")
    public ResponseEntity<List<CandidateListResponse>> getCandidateList(@RequestHeader("token") String token){
        List<CandidateListResponse> candidatesListResponse= candidateListService.getCandidateList(token);
        return new ResponseEntity<>(candidatesListResponse, HttpStatus.OK);
    }
    @PostMapping("/voteCandidate")
    public ResponseEntity<VoteResponse> voteCandidate(@RequestHeader("token") String token, @RequestBody VoteRequest voteRequest){
        VoteResponse voteResponse=voteService.voteCandidate(token,voteRequest);
        return new ResponseEntity<>(voteResponse, HttpStatus.CREATED);
    }
}
