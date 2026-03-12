package com.example.userRegistration.dto;



import com.example.userRegistration.entity.enums.UserType;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UserResponse {

    private Long id;

    private String name;

    private String email;

    private String phone;

    private UserType userType;

    private boolean kycCompleted;
}