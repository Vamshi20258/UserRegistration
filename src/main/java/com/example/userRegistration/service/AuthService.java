package com.example.userRegistration.service;

import com.example.userRegistration.dto.ApiResponse;
import com.example.userRegistration.dto.RegisterRequest;
import com.example.userRegistration.entity.User;
import com.example.userRegistration.entity.enums.UserType;
import com.example.userRegistration.exception.ResourceNotFoundException;
import com.example.userRegistration.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;

    public ApiResponse<User> register(RegisterRequest request) throws BadRequestException {

        if(userRepository.findByEmail(request.getEmail()).isPresent()){
            throw new BadRequestException("Email already exists");
        }

        if(userRepository.findByPhone(request.getPhone()).isPresent()){
            throw new BadRequestException("Phone number already exists");
        }

        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());
        user.setUserType(request.getUserType());

        if(request.getUserType() == UserType.DRIVER){

            if(request.getVehicleType() == null){
                throw new BadRequestException("Vehicle type required for driver");
            }

            user.setVehicleType(request.getVehicleType());
            user.setKycCompleted(false);
        }
        else{

            user.setVehicleType(null);
            user.setKycCompleted(true);
        }

        userRepository.save(user);

        return new ApiResponse<>(true,"User registered",user);
    }

    public ApiResponse<String> checkUser(String email){

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        if(!user.isKycCompleted()){
            return new ApiResponse<>(true,"New user - KYC required",null);
        }

        return new ApiResponse<>(true,"Existing user",null);
    }
}