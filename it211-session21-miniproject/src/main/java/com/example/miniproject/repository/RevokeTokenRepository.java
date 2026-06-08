package com.example.miniproject.repository;

import com.example.miniproject.model.entity.RevokeToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RevokeTokenRepository extends JpaRepository<RevokeToken, Long> {
    Optional<RevokeToken> findByToken(String token);
}
