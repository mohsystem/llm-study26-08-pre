package com.um.springbootprojstructure.repository;

import com.um.springbootprojstructure.entity.RefreshSession;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.Optional;

public interface RefreshSessionRepository extends JpaRepository<RefreshSession, Long> {
    Optional<RefreshSession> findByTokenHash(String tokenHash);
    long deleteByExpiresAtBefore(Instant cutoff);
}
