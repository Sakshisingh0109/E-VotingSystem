package com.smile.onlinevoting.repository;


import com.smile.onlinevoting.entity.UserDetails;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository <UserDetails, Long>{

    boolean existsByEmail(String email);
    boolean existsByUsername(String username);
    Optional<UserDetails> findByUsername(String username);

    Optional<UserDetails> findByEmail(String email);

    boolean existsByUsernameAndIdNot(@NotBlank String username, Long id);

    boolean existsByEmailAndIdNot(@NotBlank String email, Long id);
}
