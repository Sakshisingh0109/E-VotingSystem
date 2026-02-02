package com.smile.onlinevoting.entity;


import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

@Entity
@Data
public class UserDetails {

    public enum Gender{
        MALE,
        FEMALE,
        OTHER
    }

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;
    private String firstname;
    private String lastname;
    private Integer age;

    @Enumerated(EnumType.STRING)
    private Gender gender;
    private String password;
    private Date dob;

    @Column(unique = true, nullable = false)
    private String email;



}

