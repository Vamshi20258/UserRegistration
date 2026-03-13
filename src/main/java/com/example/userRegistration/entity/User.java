package com.example.userRegistration.entity;

import com.example.userRegistration.entity.enums.UserType;
import com.example.userRegistration.entity.enums.VehicleType;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name="users",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = "email"),
                @UniqueConstraint(columnNames = "phone")
        })
@Data
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String email;

    private String phone;

    @Enumerated(EnumType.STRING)
    private UserType userType;

    @Enumerated(EnumType.STRING)
    private VehicleType vehicleType;

    private boolean kycCompleted;

    private LocalDateTime createdAt = LocalDateTime.now();
}