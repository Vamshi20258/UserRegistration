package com.example.userRegistration.entity;

import com.example.userRegistration.entity.enums.UserType;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name="users")
@Data
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(unique = true)
    private String email;

    private String phone;

    @Enumerated(EnumType.STRING)
    private UserType userType;

    private boolean kycCompleted;

    private LocalDateTime createdAt = LocalDateTime.now();
}