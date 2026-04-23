package com.demoapp.server.repository;

import com.demoapp.server.domain.Deal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface DealRepository extends JpaRepository<Deal, UUID> {
    @Query("select d from Deal d join fetch d.product")
    List<Deal> findAllWithProduct();

    List<Deal> findByActiveTrueAndStartsAtBeforeAndEndsAtAfter(Instant now1, Instant now2);
}