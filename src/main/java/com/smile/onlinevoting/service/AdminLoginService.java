package com.smile.onlinevoting.service;

import com.smile.onlinevoting.converter.AdminLoginConverter;
import com.smile.onlinevoting.dto.AdminLoginRequest;
import com.smile.onlinevoting.dto.AdminLoginResponse;
import com.smile.onlinevoting.entity.AdminDetails;
import com.smile.onlinevoting.repository.AdminRepository;
import org.springframework.stereotype.Service;

import java.util.Base64;

@Service
public class AdminLoginService {

    private final AdminRepository adminRepository;
    private final EncodeDecodeService encodeDecodeService;

    public AdminLoginService(AdminRepository adminRepository, EncodeDecodeService encodeDecodeService) {
        this.adminRepository = adminRepository;
        this.encodeDecodeService = encodeDecodeService;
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
}
