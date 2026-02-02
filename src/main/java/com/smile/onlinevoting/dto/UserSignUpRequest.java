package com.smile.onlinevoting.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.smile.onlinevoting.entity.UserDetails;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;


@Data
public class UserSignUpRequest {

    // TO DO - Blank handling
    @NotBlank
    private String username;

    @NotBlank
    private String firstname;
    private String lastname;

    @NotNull
    private Integer age;

    @Enumerated(EnumType.STRING)
    private UserDetails.Gender gender;

    @NotBlank
    private String password;

    @NotNull
    @DateTimeFormat(pattern = "dd/MM/yyyy")
    @JsonFormat(pattern = "dd/MM/yyyy")
    private Date dob;

    @NotBlank
    @Pattern(regexp = "^[A-Za-z0-9._%+-]+@gmail\\.com$")
    private String email;
}
