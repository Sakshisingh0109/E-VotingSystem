package com.smile.onlinevoting.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class AdminDetails {

    @Id
    private Long id;
    private String username;
    private String password;
}
