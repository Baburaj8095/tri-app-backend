package com.demoapp.server.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public class AdminDtos {
    public record UserResponse(
            UUID id,
            String name,
            String email,
            String phone,
            String role,
            String permissions,
            Instant createdAt
    ) {
    }

    public record UserRoleUpdateRequest(@NotBlank String role) {
    }

    public record UserPermissionsUpdateRequest(@NotBlank String permissions) {
    }

    public record UserCreateRequest(
            @NotBlank String name,
            String email,
            String phone,
            @NotBlank String role
    ) {
    }
    public record CategoryRequest(@NotBlank String name, String iconUrl, int sortOrder) {
    }

    public record CategoryResponse(UUID id, String name, String iconUrl, int sortOrder) {
    }

    public record ProductRequest(
            @NotBlank String title,
            String description,
            String imageUrl,
            @NotNull BigDecimal price,
            @NotNull BigDecimal mrp,
            UUID categoryId,
            BigDecimal rating,
            Boolean active
    ) {
    }

    public record ProductResponse(
            UUID id,
            String title,
            String description,
            String imageUrl,
            BigDecimal price,
            BigDecimal mrp,
            UUID categoryId,
            String categoryName,
            BigDecimal rating,
            boolean active,
            Instant createdAt
    ) {
    }

    public record BannerRequest(@NotBlank String imageUrl, String deeplink, int sortOrder, Boolean active) {
    }

    public record BannerResponse(UUID id, String imageUrl, String deeplink, int sortOrder, boolean active) {
    }

    public record DealRequest(
            @NotNull UUID productId,
            @Min(1) int offPct,
            String tag,
            @NotNull Instant startsAt,
            @NotNull Instant endsAt,
            Boolean active
    ) {
    }

    public record DealResponse(
            UUID id,
            UUID productId,
            String productTitle,
            int offPct,
            String tag,
            Instant startsAt,
            Instant endsAt,
            boolean active
    ) {
    }
}