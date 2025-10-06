package com.example.auth.repository;
import com.example.auth.model.RevokedToken; import org.springframework.data.jpa.repository.JpaRepository; import java.util.Optional;
public interface RevokedTokenRepository extends JpaRepository<RevokedToken,Long> { Optional<RevokedToken> findByJti(String jti); void deleteByExpiryAtBefore(java.time.Instant time); }
