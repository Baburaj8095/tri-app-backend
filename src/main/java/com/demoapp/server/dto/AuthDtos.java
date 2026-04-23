package com.demoapp.server.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import java.time.Instant;
import java.util.UUID;

public class AuthDtos {
    public enum Purpose {REGISTER, LOGIN}
    public enum Channel {EMAIL, PHONE}

    public record OtpRequest(
            @NotNull Purpose purpose,
            @NotNull Channel channel,
            @NotBlank String destination,
            String name
    ) {
    }

    public record OtpRequestResponse(UUID challengeId, Instant expiresAt, String devOtp) {
    }

    public record OtpVerifyRequest(@NotNull UUID challengeId, @NotBlank String otp) {
    }

    public record AuthUser(UUID id, String name, String email, String phone, String role, String permissions) {
    }

    public record AuthResponse(String token, AuthUser user) {
    }

    public record ErrorResponse(String message) {
    }
}