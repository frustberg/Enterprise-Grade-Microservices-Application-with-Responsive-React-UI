package com.example.auth.model;
import jakarta.persistence.*; import java.time.Instant;
@Entity public class RevokedToken { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id; private String jti; private Instant revokedAt; private Instant expiryAt; public RevokedToken(){} public RevokedToken(String jti, Instant revokedAt, Instant expiryAt){this.jti=jti;this.revokedAt=revokedAt;this.expiryAt=expiryAt;} public String getJti(){return jti;} public Instant getExpiryAt(){return expiryAt;} }
