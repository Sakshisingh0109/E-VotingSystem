package com.smile.onlinevoting.repository;

import com.smile.onlinevoting.entity.AdminDetails;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AdminRepository extends JpaRepository<AdminDetails, Long> {



    AdminDetails existsByUsername(String username);

    Optional<AdminDetails> findByUsername(String username);
}
