package com.demoapp.server.controller.admin;

import com.demoapp.server.domain.Banner;
import com.demoapp.server.dto.AdminDtos;
import com.demoapp.server.repository.BannerRepository;
import jakarta.validation.Valid;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/banners")
@PreAuthorize("@permissionFilter.hasAny('BANNERS')")
public class AdminBannerController {
    private final BannerRepository bannerRepository;

    public AdminBannerController(BannerRepository bannerRepository) {
        this.bannerRepository = bannerRepository;
    }

    @GetMapping
    public List<AdminDtos.BannerResponse> list() {
        return bannerRepository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @PostMapping
    public ResponseEntity<AdminDtos.BannerResponse> create(@Valid @RequestBody AdminDtos.BannerRequest request) {
        Banner banner = new Banner();
        banner.setId(UUID.randomUUID());
        applyRequest(banner, request);
        bannerRepository.save(banner);
        return ResponseEntity.status(HttpStatus.CREATED).body(toResponse(banner));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AdminDtos.BannerResponse> update(@PathVariable UUID id, @Valid @RequestBody AdminDtos.BannerRequest request) {
        Banner banner = bannerRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Banner not found"));
        applyRequest(banner, request);
        bannerRepository.save(banner);
        return ResponseEntity.ok(toResponse(banner));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        bannerRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    private void applyRequest(Banner banner, AdminDtos.BannerRequest request) {
        banner.setImageUrl(request.imageUrl());
        banner.setDeeplink(request.deeplink());
        banner.setSortOrder(request.sortOrder());
        banner.setActive(request.active() == null || request.active());
    }

    private AdminDtos.BannerResponse toResponse(Banner banner) {
        return new AdminDtos.BannerResponse(banner.getId(), banner.getImageUrl(), banner.getDeeplink(), banner.getSortOrder(), banner.isActive());
    }
}