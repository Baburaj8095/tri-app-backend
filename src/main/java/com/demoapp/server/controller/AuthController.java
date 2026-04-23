package com.demoapp.server.controller;

import com.demoapp.server.dto.AuthDtos;
import com.demoapp.server.service.OtpService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth/otp")
public class AuthController {
    private final OtpService otpService;

    public AuthController(OtpService otpService) {
        this.otpService = otpService;
    }

    @PostMapping("/request")
    public ResponseEntity<AuthDtos.OtpRequestResponse> requestOtp(@Valid @RequestBody AuthDtos.OtpRequest request) {
        return ResponseEntity.ok(otpService.requestOtp(request));
    }

    @PostMapping("/verify")
    public ResponseEntity<AuthDtos.AuthResponse> verifyOtp(@Valid @RequestBody AuthDtos.OtpVerifyRequest request) {
        return ResponseEntity.ok(otpService.verifyOtp(request));
    }
}