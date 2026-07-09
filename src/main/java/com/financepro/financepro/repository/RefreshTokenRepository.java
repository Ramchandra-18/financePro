package com.financepro.financepro.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

import com.financepro.financepro.entity.RefreshToken;

public interface RefreshTokenRepository
        extends JpaRepository<RefreshToken, Long> {

    Optional<RefreshToken> findByToken(
            String token);

    Optional<RefreshToken> findByUserUserId(
            Long userId);

    @Modifying
    @Transactional
    void deleteByUserUserId(
            Long userId);
}