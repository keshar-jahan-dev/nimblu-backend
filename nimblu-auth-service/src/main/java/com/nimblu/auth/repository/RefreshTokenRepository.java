
package com.nimblu.auth.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Query;

import jakarta.persistence.LockModeType;

import com.nimblu.auth.entity.RefreshToken;

import java.time.LocalDateTime;
import org.springframework.data.jpa.repository.Modifying;

public interface RefreshTokenRepository
        extends JpaRepository<RefreshToken, UUID> {

    Optional<RefreshToken> findByTokenHash(String tokenHash);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT r FROM RefreshToken r WHERE r.tokenHash = :tokenHash")
    Optional<RefreshToken> findByTokenHashForUpdate(
            @Param("tokenHash") String tokenHash);

    void deleteAllByUserId(UUID userId);
    
    
    
    @Modifying
    @Query("""
        UPDATE RefreshToken r
        SET r.revoked = true,
            r.revokedAt = :revokedAt
        WHERE r.user.id = :userId
          AND r.revoked = false
        """)
    int revokeAllActiveByUserId(
            @Param("userId") UUID userId,
            @Param("revokedAt") LocalDateTime revokedAt
    );
}
