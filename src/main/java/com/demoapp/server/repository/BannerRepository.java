package com.demoapp.server.repository;

import com.demoapp.server.domain.Banner;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BannerRepository extends JpaRepository<Banner, UUID> {
    List<Banner> findByActiveTrueOrderBySortOrderAsc();
}