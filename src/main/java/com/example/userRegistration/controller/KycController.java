package com.example.userRegistration.controller;

import com.example.userRegistration.dto.KycRequest;
import com.example.userRegistration.dto.ApiResponse;
import com.example.userRegistration.entity.Kyc;
import com.example.userRegistration.service.KycService;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/kyc")
@RequiredArgsConstructor
public class KycController {

    private final KycService kycService;

    @PostMapping("/submit")
    public ApiResponse<Kyc> submitKyc(@RequestBody KycRequest request){
        return kycService.submitKyc(request);
    }

    @GetMapping("/status/{userId}")
    public ApiResponse<Kyc> getKycStatus(@PathVariable Long userId){
        return kycService.getKycStatus(userId);
    }
}