package com.example.userRegistration.entity;

import com.example.userRegistration.entity.enums.KycStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
@Entity
@Table(name="kyc",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = "aadhaar"),
                @UniqueConstraint(columnNames = "pan"),
                @UniqueConstraint(columnNames = "licenseNumber")
        })
@Data
public class Kyc {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;

    private String aadhaar;

    private String pan;

    private String licenseNumber;

    @Enumerated(EnumType.STRING)
    private KycStatus status;

}