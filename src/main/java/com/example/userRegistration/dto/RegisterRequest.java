package com.example.userRegistration.dto;

import com.example.userRegistration.entity.enums.UserType;
import com.example.userRegistration.entity.enums.VehicleType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class RegisterRequest {
    @NotNull
    private String name;
    @NotNull
    private String email;
    @NotNull
    private String phone;
    @NotNull
    private UserType userType;

    private VehicleType vehicleType;

}