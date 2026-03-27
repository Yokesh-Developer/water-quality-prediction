package com.water.waterquality.model;

import jakarta.persistence.*;

@Entity
@Table(name = "users")   // ✅ good practice
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;
    private String password;

    // ✅ GETTERS & SETTERS

    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {   // 🔥 THIS FIXES YOUR ERROR
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}