package com.smile.onlinevoting.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

@Data
@Entity
public class CandidateDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String firstname;
    private String lastname;
    private String username;
    private String partyName;
    private String partySymbol;
    private Integer age;

    @Enumerated(EnumType.STRING)
    private UserDetails.Gender gender;



}
