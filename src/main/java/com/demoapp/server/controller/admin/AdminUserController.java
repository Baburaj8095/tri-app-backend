package com.demoapp.server.controller.admin;

import com.demoapp.server.domain.User;
import com.demoapp.server.dto.AdminDtos;
import com.demoapp.server.repository.UserRepository;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.stream.Collectors;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/super/users")
@PreAuthorize("hasRole('SUPER_ADMIN')")
public class AdminUserController {
    private final UserRepository userRepository;

    public AdminUserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping
    public List<AdminDtos.UserResponse> list() {
        return userRepository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @PostMapping
    public ResponseEntity<AdminDtos.UserResponse> create(@Valid @RequestBody AdminDtos.UserCreateRequest request) {
        User user = new User();
        user.setId(UUID.randomUUID());
        user.setName(request.name());
        user.setEmail(request.email());
        user.setPhone(request.phone());
        user.setRole(request.role().toUpperCase(Locale.ROOT));
        user.setPermissions(defaultPermissionsForRole(user.getRole()));
        user.setCreatedAt(java.time.Instant.now());
        userRepository.save(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(toResponse(user));
    }

    @PutMapping("/{id}/role")
    public ResponseEntity<AdminDtos.UserResponse> updateRole(
            @PathVariable UUID id,
            @Valid @RequestBody AdminDtos.UserRoleUpdateRequest request) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        user.setRole(request.role().toUpperCase(Locale.ROOT));
        user.setPermissions(defaultPermissionsForRole(user.getRole()));
        userRepository.save(user);
        return ResponseEntity.status(HttpStatus.OK).body(toResponse(user));
    }

    @PutMapping("/{id}/permissions")
    public ResponseEntity<AdminDtos.UserResponse> updatePermissions(
            @PathVariable UUID id,
            @Valid @RequestBody AdminDtos.UserPermissionsUpdateRequest request) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        user.setPermissions(request.permissions());
        userRepository.save(user);
        return ResponseEntity.status(HttpStatus.OK).body(toResponse(user));
    }

    private AdminDtos.UserResponse toResponse(User user) {
        return new AdminDtos.UserResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getPhone(),
                user.getRole(),
                user.getPermissions(),
                user.getCreatedAt()
        );
    }

    private String defaultPermissionsForRole(String role) {
        return switch (role) {
            case "SUPER_ADMIN" -> "DASHBOARD,CATEGORIES,PRODUCTS,BANNERS,DEALS,USERS";
            case "ADMIN" -> "DASHBOARD,CATEGORIES,PRODUCTS,BANNERS,DEALS";
            default -> "HOME,PROFILE";
        };
    }
}