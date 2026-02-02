package com.smile.onlinevoting.service;

import com.smile.onlinevoting.entity.AdminDetails;
import com.smile.onlinevoting.entity.UserDetails;
import com.smile.onlinevoting.repository.AdminRepository;
import com.smile.onlinevoting.repository.UserRepository;
import com.smile.onlinevoting.util.DateTimeUtils;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Base64;
import java.util.Date;

@Service
@RequiredArgsConstructor
public class EncodeDecodeService {

    private final UserRepository userRepository;
    private final AdminRepository adminRepository;

    public AdminDetails decodeAdminToken(String token){
        String decodedToken= new String(Base64.getDecoder().decode(token));
        String[] arr = decodedToken.split("_");
        Long adminId= Long.valueOf((arr[0]));
        Long tokenCreatedAtMillis=Long.parseLong(arr[1]);
        Date tokenCreatedAt= DateTimeUtils.getDateFromTimeMillis(tokenCreatedAtMillis);
        Date currentDateTime = DateTimeUtils.getCurrentDate();
        long tokenValidityTime=60*60*1000;
        Date validUpTo = new Date(tokenCreatedAt.getTime() + tokenValidityTime);
        if(currentDateTime.after(validUpTo)) {
            throw new IllegalArgumentException("Token expired");
        }
        return adminRepository.findById(adminId)
                .orElseThrow(()-> new IllegalArgumentException("Wrong admin details"));
    }

    public UserDetails decodedToken(String token) {
        String decodedToken= new String(Base64.getDecoder().decode(token));
        String[] arr = decodedToken.split("_");
        Long userId= Long.valueOf((arr[0]));
        Long tokenCreatedAtMillis=Long.parseLong(arr[1]);
        Date tokenCreatedAt= DateTimeUtils.getDateFromTimeMillis(tokenCreatedAtMillis);
        Date currentDateTime = DateTimeUtils.getCurrentDate();
        long tokenValidityTime=60*60*1000;
        Date validUpTo = new Date(tokenCreatedAt.getTime() + tokenValidityTime);
        if(currentDateTime.after(validUpTo)) {
            throw new IllegalArgumentException("Token expired");
        }
        return userRepository.findById(userId)
                .orElseThrow(()-> new IllegalArgumentException("User not found"));
    }

    public String encodedToken(@NotBlank Long id) {
        String  token= id + "_" + new Date().getTime();
        return Base64.getEncoder().encodeToString(token.getBytes());
    }
}
