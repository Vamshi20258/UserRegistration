package com.example.userRegistration.controller;

import com.example.userRegistration.*;

import com.example.userRegistration.dto.ApiResponse;
import com.example.userRegistration.entity.Kyc;
import com.example.userRegistration.entity.User;
import com.example.userRegistration.entity.enums.KycStatus;
import com.example.userRegistration.entity.enums.UserType;
import com.example.userRegistration.repository.KycRepository;
import com.example.userRegistration.repository.UserRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final UserRepository userRepository;
    private final KycRepository kycRepository;

    @GetMapping("/users")
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<List<User>> getAllUsers(){

        List<User> users = userRepository.findAll();

        return new ApiResponse<>(true,"Users fetched",users);
    }

    @PutMapping("/kyc/approve/{kycId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<Kyc> approveKyc(@PathVariable Long kycId){

        Kyc kyc = kycRepository.findById(kycId)
                .orElseThrow();

        kyc.setStatus(KycStatus.APPROVED);

        kycRepository.save(kyc);

        return new ApiResponse<>(true,"KYC Approved",kyc);
    }

    @PutMapping("/kyc/reject/{kycId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<Kyc> rejectKyc(@PathVariable Long kycId){

        Kyc kyc = kycRepository.findById(kycId)
                .orElseThrow();

        kyc.setStatus(KycStatus.REJECTED);

        kycRepository.save(kyc);

        return new ApiResponse<>(true,"KYC Rejected",kyc);
    }
    @GetMapping("/drivers/approved")
    public List<Kyc> approvedDrivers(){

        return kycRepository.findByStatus(KycStatus.APPROVED);

    }
    @GetMapping("/drivers/pending")
    public List<Kyc> pendingDrivers(){

        return kycRepository.findByStatus(KycStatus.PENDING);

    }
    @GetMapping("/drivers/rejected")
    public List<Kyc> rejectedDrivers(){

        return kycRepository.findByStatus(KycStatus.REJECTED);

    }@GetMapping("/consumers/approved")
    public List<User> approvedConsumers(){

        return userRepository.findByUserType(UserType.CONSUMER);

    }
}
