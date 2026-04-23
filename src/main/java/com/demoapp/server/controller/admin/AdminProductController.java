package com.demoapp.server.controller.admin;

import com.demoapp.server.domain.Category;
import com.demoapp.server.domain.Product;
import com.demoapp.server.dto.AdminDtos;
import com.demoapp.server.repository.CategoryRepository;
import com.demoapp.server.repository.ProductRepository;
import jakarta.validation.Valid;
import java.time.Instant;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/products")
@PreAuthorize("@permissionFilter.hasAny('PRODUCTS')")
public class AdminProductController {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public AdminProductController(ProductRepository productRepository, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    @GetMapping
    public Page<AdminDtos.ProductResponse> list(@RequestParam(required = false) UUID categoryId,
                                                @RequestParam(required = false) Boolean active,
                                                @RequestParam(required = false) String search,
                                                @RequestParam(defaultValue = "0") int page,
                                                @RequestParam(defaultValue = "20") int size) {
        return productRepository.search(categoryId, active, search, PageRequest.of(page, size))
                .map(this::toResponse);
    }

    @PostMapping
    public ResponseEntity<AdminDtos.ProductResponse> create(@Valid @RequestBody AdminDtos.ProductRequest request) {
        Product product = new Product();
        product.setId(UUID.randomUUID());
        applyRequest(product, request);
        product.setCreatedAt(Instant.now());
        productRepository.save(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(toResponse(product));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AdminDtos.ProductResponse> update(@PathVariable UUID id, @Valid @RequestBody AdminDtos.ProductRequest request) {
        Product product = productRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Product not found"));
        applyRequest(product, request);
        productRepository.save(product);
        return ResponseEntity.ok(toResponse(product));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        productRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    private void applyRequest(Product product, AdminDtos.ProductRequest request) {
        product.setTitle(request.title());
        product.setDescription(request.description());
        product.setImageUrl(request.imageUrl());
        product.setPrice(request.price());
        product.setMrp(request.mrp());
        product.setRating(request.rating());
        product.setActive(request.active() == null || request.active());
        if (request.categoryId() != null) {
            Category category = categoryRepository.findById(request.categoryId())
                    .orElseThrow(() -> new IllegalArgumentException("Category not found"));
            product.setCategory(category);
        } else {
            product.setCategory(null);
        }
    }

    private AdminDtos.ProductResponse toResponse(Product product) {
        UUID categoryId = product.getCategory() != null ? product.getCategory().getId() : null;
        String categoryName = product.getCategory() != null ? product.getCategory().getName() : null;
        return new AdminDtos.ProductResponse(
                product.getId(),
                product.getTitle(),
                product.getDescription(),
                product.getImageUrl(),
                product.getPrice(),
                product.getMrp(),
                categoryId,
                categoryName,
                product.getRating(),
                product.isActive(),
                product.getCreatedAt()
        );
    }
}