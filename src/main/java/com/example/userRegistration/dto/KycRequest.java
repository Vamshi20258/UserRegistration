package com.example.userRegistration.dto;

import lombok.Data;

@Data
public class KycRequest {

    private Long userId;

    private String aadhaar;

    private String pan;

    private String licenseNumber;

}
