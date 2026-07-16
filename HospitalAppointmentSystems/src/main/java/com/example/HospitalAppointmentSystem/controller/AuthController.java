package com.example.HospitalAppointmentSystem.controller;

import com.example.HospitalAppointmentSystem.dto.*;
import com.example.HospitalAppointmentSystem.service.AuthService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    private final AuthService authService;


    // REGISTER
    @PostMapping("/register")
    public ResponseEntity<ApiResponse<AuthResponse>> register(
            @Valid @RequestBody RegisterRequest request) {

        AuthResponse response = authService.register(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(
                new ApiResponse<>(
                        "Registration successful.",
                        response
                )
        );
    }


    // LOGIN
    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthResponse>> login(
            @Valid @RequestBody LoginRequest request) {

        AuthResponse response = authService.login(request);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        "Login successful.",
                        response
                )
        );
    }


    // CHANGE PASSWORD
    @PutMapping("/change-password")
    public ResponseEntity<ApiResponse<String>> changePassword(
            Authentication authentication,
            @Valid @RequestBody ChangePasswordDTO dto) {

        String email = authentication.getName();

        String message = authService.changePassword(email, dto);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        "Password changed successfully.",
                        message
                )
        );
    }


    // FORGOT PASSWORD
    @PutMapping("/forgot-password")
    public ResponseEntity<ApiResponse<String>> forgotPassword(
            @Valid @RequestBody ForgotPasswordDTO dto) {

        String message = authService.forgotPassword(dto);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        "Password reset request successful.",
                        message
                )
        );
    }


    // GET PROFILE
    @GetMapping("/me")
    public ResponseEntity<ApiResponse<ProfileResponseDTO>> getProfile(
            Authentication authentication) {

        ProfileResponseDTO profile =
                authService.getProfile(authentication.getName());

        return ResponseEntity.ok(
                new ApiResponse<>(
                        "Profile retrieved successfully.",
                        profile
                )
        );
    }
}