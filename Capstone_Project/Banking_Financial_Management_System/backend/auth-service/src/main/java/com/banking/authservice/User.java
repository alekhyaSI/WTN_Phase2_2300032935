package com.banking.authservice;
import jakarta.persistence.*;
@Entity @Table(name="users") public class User { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; @Column(nullable=false,unique=true) public String email; @Column(name="password_hash",nullable=false) public String passwordHash; @Column(nullable=false) public String role="CUSTOMER"; }
