package com.demoapp.server.controller.admin;

import com.demoapp.server.domain.Deal;
import com.demoapp.server.domain.Product;
import com.demoapp.server.dto.AdminDtos;
import com.demoapp.server.repository.DealRepository;
import com.demoapp.server.repository.ProductRepository;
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
@RequestMapping("/api/admin/deals")
@PreAuthorize("@permissionFilter.hasAny('DEALS')")
public class AdminDealController {
    private final DealRepository dealRepository;
    private final ProductRepository productRepository;

    public AdminDealController(DealRepository dealRepository, ProductRepository productRepository) {
        this.dealRepository = dealRepository;
        this.productRepository = productRepository;
    }

    @GetMapping
    public List<AdminDtos.DealResponse> list() {
        return dealRepository.findAllWithProduct().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @PostMapping
    public ResponseEntity<AdminDtos.DealResponse> create(@Valid @RequestBody AdminDtos.DealRequest request) {
        Deal deal = new Deal();
        deal.setId(UUID.randomUUID());
        applyRequest(deal, request);
        dealRepository.save(deal);
        return ResponseEntity.status(HttpStatus.CREATED).body(toResponse(deal));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AdminDtos.DealResponse> update(@PathVariable UUID id, @Valid @RequestBody AdminDtos.DealRequest request) {
        Deal deal = dealRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Deal not found"));
        applyRequest(deal, request);
        dealRepository.save(deal);
        return ResponseEntity.ok(toResponse(deal));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        dealRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    private void applyRequest(Deal deal, AdminDtos.DealRequest request) {
        Product product = productRepository.findById(request.productId())
                .orElseThrow(() -> new IllegalArgumentException("Product not found"));
        deal.setProduct(product);
        deal.setOffPct(request.offPct());
        deal.setTag(request.tag());
        deal.setStartsAt(request.startsAt());
        deal.setEndsAt(request.endsAt());
        deal.setActive(request.active() == null || request.active());
    }

    private AdminDtos.DealResponse toResponse(Deal deal) {
        return new AdminDtos.DealResponse(
                deal.getId(),
                deal.getProduct().getId(),
                deal.getProduct().getTitle(),
                deal.getOffPct(),
                deal.getTag(),
                deal.getStartsAt(),
                deal.getEndsAt(),
                deal.isActive()
        );
    }
}