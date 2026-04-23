package com.demoapp.server.controller.admin;

import com.demoapp.server.domain.Category;
import com.demoapp.server.dto.AdminDtos;
import com.demoapp.server.repository.CategoryRepository;
import jakarta.validation.Valid;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/categories")
@PreAuthorize("@permissionFilter.hasAny('CATEGORIES')")
public class AdminCategoryController {
    private final CategoryRepository categoryRepository;

    public AdminCategoryController(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @GetMapping
    public List<AdminDtos.CategoryResponse> list() {
        return categoryRepository.findAll().stream()
                .map(c -> new AdminDtos.CategoryResponse(c.getId(), c.getName(), c.getIconUrl(), c.getSortOrder()))
                .collect(Collectors.toList());
    }

    @PostMapping
    public ResponseEntity<AdminDtos.CategoryResponse> create(@Valid @RequestBody AdminDtos.CategoryRequest request) {
        Category category = new Category();
        category.setId(UUID.randomUUID());
        category.setName(request.name());
        category.setIconUrl(request.iconUrl());
        category.setSortOrder(request.sortOrder());
        categoryRepository.save(category);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new AdminDtos.CategoryResponse(category.getId(), category.getName(), category.getIconUrl(), category.getSortOrder()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AdminDtos.CategoryResponse> update(@PathVariable UUID id, @Valid @RequestBody AdminDtos.CategoryRequest request) {
        Category category = categoryRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Category not found"));
        category.setName(request.name());
        category.setIconUrl(request.iconUrl());
        category.setSortOrder(request.sortOrder());
        categoryRepository.save(category);
        return ResponseEntity.ok(new AdminDtos.CategoryResponse(category.getId(), category.getName(), category.getIconUrl(), category.getSortOrder()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        categoryRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}