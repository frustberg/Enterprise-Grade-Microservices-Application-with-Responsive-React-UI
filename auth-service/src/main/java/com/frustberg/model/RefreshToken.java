package com.example.auth.model;
import jakarta.persistence.*; import java.time.Instant;
@Entity public class RefreshToken { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id; private String token; private String username; private Instant expiryDate; public RefreshToken(){} public RefreshToken(String t,String u,Instant e){this.token=t;this.username=u;this.expiryDate=e;} public Long getId(){return id;} public String getToken(){return token;} public String getUsername(){return username;} public Instant getExpiryDate(){return expiryDate;} }
