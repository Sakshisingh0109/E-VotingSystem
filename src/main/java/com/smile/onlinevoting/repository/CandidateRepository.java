package com.smile.onlinevoting.repository;


import com.smile.onlinevoting.entity.CandidateDetails;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CandidateRepository extends JpaRepository<CandidateDetails, Long> {

    boolean existsByUsername(String username);
}
