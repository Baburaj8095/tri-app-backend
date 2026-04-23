package com.demoapp.server.repository;

import com.demoapp.server.domain.Product;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductRepository extends JpaRepository<Product, UUID> {
    @Query("select p from Product p " +
        "where (:categoryId is null or p.category.id = :categoryId) " +
        "and (:active is null or p.active = :active) " +
        "and (:search is null or p.title like concat('%', :search, '%'))")
    Page<Product> search(@Param("categoryId") UUID categoryId,
                         @Param("active") Boolean active,
                         @Param("search") String search,
                         Pageable pageable);
}