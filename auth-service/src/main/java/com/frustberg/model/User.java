package com.example.auth.model;
import jakarta.persistence.*;
@Entity @Table(name="users") public class User { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id; private String username; private String password; private String role; public User(){} public User(String u,String p,String r){this.username=u;this.password=p;this.role=r;} public Long getId(){return id;} public String getUsername(){return username;} public String getPassword(){return password;} public String getRole(){return role;} public void setPassword(String p){this.password=p;} }
