package com.demoapp.server.service;

import com.demoapp.server.config.AppProperties;
import com.demoapp.server.domain.OtpChallenge;
import com.demoapp.server.domain.User;
import com.demoapp.server.dto.AuthDtos;
import com.demoapp.server.repository.OtpChallengeRepository;
import com.demoapp.server.repository.UserRepository;
import com.demoapp.server.security.JwtService;
import com.demoapp.server.security.JwtUser;
import java.security.SecureRandom;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Optional;
import java.util.UUID;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OtpService {
    private final OtpChallengeRepository otpChallengeRepository;
    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final AppProperties appProperties;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
    private final SecureRandom random = new SecureRandom();

    public OtpService(OtpChallengeRepository otpChallengeRepository,
                      UserRepository userRepository,
                      JwtService jwtService,
                      AppProperties appProperties) {
        this.otpChallengeRepository = otpChallengeRepository;
        this.userRepository = userRepository;
        this.jwtService = jwtService;
        this.appProperties = appProperties;
    }

    @Transactional
    public AuthDtos.OtpRequestResponse requestOtp(AuthDtos.OtpRequest request) {
        validateDestination(request);
        if (request.purpose() == AuthDtos.Purpose.REGISTER && (request.name() == null || request.name().isBlank())) {
            throw new IllegalArgumentException("Name is required for registration");
        }
        Instant now = Instant.now();
        Instant since = now.minus(appProperties.getOtp().getThrottleSeconds(), ChronoUnit.SECONDS);
        Optional<OtpChallenge> recent = otpChallengeRepository.findRecentUnconsumed(request.destination(), request.purpose().name(), since);
        if (recent.isPresent()) {
            OtpChallenge challenge = recent.get();
            if (challenge.getThrottledUntil() == null || challenge.getThrottledUntil().isAfter(now)) {
                throw new OtpThrottleException("OTP recently requested. Please wait before retrying.");
            }
        }

        String otp = String.format("%06d", random.nextInt(1_000_000));
        OtpChallenge challenge = new OtpChallenge();
        challenge.setId(UUID.randomUUID());
        challenge.setPurpose(request.purpose().name());
        challenge.setChannel(request.channel().name());
        challenge.setDestination(request.destination());
        challenge.setName(request.name());
        challenge.setOtpHash(encoder.encode(otp));
        challenge.setExpiresAt(now.plus(appProperties.getOtp().getExpiryMinutes(), ChronoUnit.MINUTES));
        challenge.setAttempts(0);
        challenge.setMaxAttempts(5);
        challenge.setThrottledUntil(now.plus(appProperties.getOtp().getThrottleSeconds(), ChronoUnit.SECONDS));
        challenge.setCreatedAt(now);
        otpChallengeRepository.save(challenge);

        String devOtp = appProperties.getOtp().isDevEcho() ? otp : null;
        return new AuthDtos.OtpRequestResponse(challenge.getId(), challenge.getExpiresAt(), devOtp);
    }

    @Transactional
    public AuthDtos.AuthResponse verifyOtp(AuthDtos.OtpVerifyRequest request) {
        OtpChallenge challenge = otpChallengeRepository.findById(request.challengeId())
                .orElseThrow(() -> new IllegalArgumentException("Invalid challenge"));
        Instant now = Instant.now();

        if (challenge.getConsumedAt() != null) {
            throw new IllegalStateException("OTP already used");
        }
        if (challenge.getExpiresAt().isBefore(now)) {
            throw new IllegalStateException("OTP expired");
        }
        if (challenge.getAttempts() >= challenge.getMaxAttempts()) {
            throw new IllegalStateException("Max attempts exceeded");
        }
        if (!encoder.matches(request.otp(), challenge.getOtpHash())) {
            challenge.setAttempts(challenge.getAttempts() + 1);
            otpChallengeRepository.save(challenge);
            throw new IllegalArgumentException("Invalid OTP");
        }

        challenge.setConsumedAt(now);
        otpChallengeRepository.save(challenge);

        User user = resolveUser(challenge);
        String permissions = user.getPermissions();
        if (permissions == null || permissions.isBlank()) {
            permissions = defaultPermissionsForRole(user.getRole());
            user.setPermissions(permissions);
            userRepository.save(user);
        }
        JwtUser jwtUser = new JwtUser(user.getId().toString(), user.getRole(), challenge.getDestination(), permissions);
        String token = jwtService.generateToken(jwtUser);
        AuthDtos.AuthUser authUser = new AuthDtos.AuthUser(
                user.getId(), user.getName(), user.getEmail(), user.getPhone(), user.getRole(), permissions);
        return new AuthDtos.AuthResponse(token, authUser);
    }

    private void validateDestination(AuthDtos.OtpRequest request) {
        if (request.channel() == AuthDtos.Channel.EMAIL) {
            if (!request.destination().matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
                throw new IllegalArgumentException("Invalid email format");
            }
        } else {
            if (!request.destination().matches("^\\+?[0-9]{7,15}$")) {
                throw new IllegalArgumentException("Invalid phone format");
            }
        }
    }

    private User resolveUser(OtpChallenge challenge) {
        if ("REGISTER".equals(challenge.getPurpose())) {
            return createUserForRegistration(challenge);
        }
        return findExistingUser(challenge);
    }

    private User createUserForRegistration(OtpChallenge challenge) {
        if ("EMAIL".equals(challenge.getChannel())) {
            return userRepository.findByEmail(challenge.getDestination())
                    .orElseGet(() -> createNewUser(challenge, challenge.getName()));
        }
        return userRepository.findByPhone(challenge.getDestination())
                .orElseGet(() -> createNewUser(challenge, challenge.getName()));
    }

    private User findExistingUser(OtpChallenge challenge) {
        if ("EMAIL".equals(challenge.getChannel())) {
            return userRepository.findByEmail(challenge.getDestination())
                    .orElseThrow(() -> new IllegalArgumentException("User not found"));
        }
        return userRepository.findByPhone(challenge.getDestination())
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
    }

    private User createNewUser(OtpChallenge challenge, String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name is required for registration");
        }
        User user = new User();
        user.setId(UUID.randomUUID());
        user.setName(name);
        if ("EMAIL".equals(challenge.getChannel())) {
            user.setEmail(challenge.getDestination());
        } else {
            user.setPhone(challenge.getDestination());
        }
        user.setRole("USER");
        user.setPermissions("HOME,PROFILE");
        user.setCreatedAt(Instant.now());
        return userRepository.save(user);
    }

    private String defaultPermissionsForRole(String role) {
        return switch (role) {
            case "SUPER_ADMIN" -> "DASHBOARD,CATEGORIES,PRODUCTS,BANNERS,DEALS,USERS";
            case "ADMIN" -> "DASHBOARD,CATEGORIES,PRODUCTS,BANNERS,DEALS";
            default -> "HOME,PROFILE";
        };
    }

    public static class OtpThrottleException extends RuntimeException {
        public OtpThrottleException(String message) {
            super(message);
        }
    }
}