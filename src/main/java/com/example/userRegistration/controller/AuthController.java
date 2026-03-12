package com.example.userRegistration.controller;

import com.example.userRegistration.dto.ApiResponse;
import com.example.userRegistration.dto.RegisterRequest;
import com.example.userRegistration.entity.User;
import com.example.userRegistration.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ApiResponse<User> register(@Valid @RequestBody RegisterRequest request) throws BadRequestException {

        return authService.register(request);

    }

    @GetMapping("/check-user")
    public ApiResponse<String> checkUser(@RequestParam String email){

        return authService.checkUser(email);

    }

}