package com.demoapp.server.repository;

import com.demoapp.server.domain.OtpChallenge;
import java.time.Instant;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface OtpChallengeRepository extends JpaRepository<OtpChallenge, UUID> {
    @Query("select c from OtpChallenge c where c.destination = :destination and c.purpose = :purpose and c.consumedAt is null and c.createdAt >= :since")
    Optional<OtpChallenge> findRecentUnconsumed(@Param("destination") String destination,
                                                @Param("purpose") String purpose,
                                                @Param("since") Instant since);
}