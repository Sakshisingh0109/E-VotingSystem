package com.smile.onlinevoting.service;

import com.smile.onlinevoting.converter.*;
import com.smile.onlinevoting.dto.*;
import com.smile.onlinevoting.entity.AdminDetails;
import com.smile.onlinevoting.entity.CandidateDetails;
import com.smile.onlinevoting.repository.AdminRepository;
import com.smile.onlinevoting.repository.CandidateRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

import java.util.Base64;
import java.util.List;

@Service
public class AdminService {

    private final AdminRepository adminRepository;
    private final EncodeDecodeService encodeDecodeService;
    private final CandidateRepository candidateRepository;

    public AdminService(AdminRepository adminRepository, EncodeDecodeService encodeDecodeService, CandidateRepository candidateRepository) {
        this.adminRepository = adminRepository;
        this.encodeDecodeService = encodeDecodeService;
        this.candidateRepository = candidateRepository;
    }

    public AdminLoginResponse adminLogin(AdminLoginRequest adminLoginRequest) {

        AdminDetails admin=adminRepository.findByUsername(adminLoginRequest.getUsername())
                .orElseThrow(()-> new IllegalArgumentException("Wrong username."));


        String encodePassword=Base64.getEncoder().encodeToString(adminLoginRequest.getPassword().getBytes()); //I01hbmlzaDAxMDk=
        if(!admin.getPassword().equals(encodePassword)){
            throw new IllegalArgumentException("Wrong password.");
        }


        String token=encodeDecodeService.encodedToken(admin.getId());
        return AdminLoginConverter.loginResponse(token);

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

        CandidateDetails candidateDetails= AddCandidateConverter.addCandidateDetails(request);
        candidateRepository.save(candidateDetails);
        return AddCandidateConverter.addCandidateResponse();
    }


    public List<CandidateListResponse> getCandidateList(String token) {

        encodeDecodeService.decodeAdminToken(token);

        List<CandidateDetails> candidateDetails=candidateRepository.findAll();
        return CandidateListConverter.getCandidatesList(candidateDetails);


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


    public DeleteCandidateResponse deleteCandidate(String token, Long candidateId) {

        encodeDecodeService.decodeAdminToken(token);

        CandidateDetails candidate=candidateRepository.findById(candidateId)
                .orElseThrow(()->new IllegalArgumentException("Candidate not exists."));

        candidateRepository.delete(candidate);
        return DeleteCandidateConverter.deleteCandidate();


    }

}
