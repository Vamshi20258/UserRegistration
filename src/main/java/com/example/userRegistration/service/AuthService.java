package com.example.userRegistration.service;

import com.example.userRegistration.dto.ApiResponse;
import com.example.userRegistration.dto.RegisterRequest;
import com.example.userRegistration.entity.User;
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
            throw new BadRequestException("User already exists");
        }

        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());
        user.setUserType(request.getUserType());
        user.setKycCompleted(false);

        userRepository.save(user);

        return new ApiResponse<>(true,"User Registered Successfully",user);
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