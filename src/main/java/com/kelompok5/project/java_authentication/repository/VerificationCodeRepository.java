package com.kelompok5.project.java_authentication.repository;

import com.kelompok5.project.java_authentication.model.VerificationCode;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface VerificationCodeRepository extends JpaRepository<VerificationCode, Long>{
    Optional<VerificationCode> findByEmail(String email);   
}
