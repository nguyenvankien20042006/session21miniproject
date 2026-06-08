package com.example.miniproject.service;

import com.example.miniproject.model.entity.RefreshToken;
import com.example.miniproject.model.entity.User;
import com.example.miniproject.repository.RefreshTokenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RefreshTokenService {
    private final RefreshTokenRepository refreshTokenRepository;
    @Value("${jwt.refresh_expiration}")
    private Long refreshTokenDuration;

    public RefreshToken generateRefreshToken(User user) {
        RefreshToken refreshToken = RefreshToken.builder()
                .user(user)
                .token(UUID.randomUUID().toString())
                .revoked(false)
                .expiresAt(new Date(System.currentTimeMillis() + refreshTokenDuration))
                .build();
        return refreshTokenRepository.save(refreshToken);
    }

    public RefreshToken findByToken(String token) {
        return refreshTokenRepository.findByToken(token).orElseThrow(() -> new RuntimeException("Invalid refresh token"));
    }

    public Boolean verifyToken(String token) {
        RefreshToken refreshToken = findByToken(token);
        if (refreshToken.getRevoked() || refreshToken.getExpiresAt().before(new Date())) {
            return false;
        }
        return true;
    }

    public RefreshToken revokeToken(String token) {
        RefreshToken refreshToken = findByToken(token);
        refreshToken.setRevoked(true);
        return refreshTokenRepository.save(refreshToken);
    }
}
