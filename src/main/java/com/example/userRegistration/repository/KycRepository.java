package com.example.userRegistration.repository;

import com.example.userRegistration.entity.Kyc;
import com.example.userRegistration.entity.enums.KycStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface KycRepository extends JpaRepository<Kyc,Long> {

    Optional<Kyc> findByUserId(Long userId);
    List<Kyc> findByStatus(KycStatus status);

}
