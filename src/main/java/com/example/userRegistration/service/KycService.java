package com.example.userRegistration.service;

import com.example.userRegistration.dto.ApiResponse;
import com.example.userRegistration.dto.KycRequest;
import com.example.userRegistration.entity.Kyc;
import com.example.userRegistration.entity.User;
import com.example.userRegistration.entity.enums.KycStatus;
import com.example.userRegistration.exception.ResourceNotFoundException;
import com.example.userRegistration.repository.KycRepository;
import com.example.userRegistration.repository.UserRepository;
import lombok.*;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class KycService {

    private final KycRepository kycRepository;
    private final UserRepository userRepository;

    public ApiResponse<Kyc> submitKyc(KycRequest request){

        User user=userRepository.findById(request.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Kyc kyc=new Kyc();

        kyc.setUserId(request.getUserId());
        kyc.setAadhaar(request.getAadhaar());
        kyc.setPan(request.getPan());
        kyc.setLicenseNumber(request.getLicenseNumber());
        kyc.setStatus(KycStatus.PENDING);

        kycRepository.save(kyc);

        user.setKycCompleted(true);
        userRepository.save(user);

        return new ApiResponse<>(true,"KYC submitted successfully",kyc);

    }
    public ApiResponse<Kyc> getKycStatus(Long userId){

        Kyc kyc = kycRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("KYC not found"));

        return new ApiResponse<>(true,"KYC status fetched",kyc);
    }

}
