package com.example.demo.entity;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore; // Import thêm cái này để tránh lỗi vòng lặp khi trả về JSON

import java.util.List;

@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 50, nullable = false)
    private String email;

    @Column(length = 255, nullable = false)
    private String password;

    @Column(length = 45)
    private String role;

    @OneToMany(mappedBy = "user")
    @JsonIgnore // Quan trọng: Thêm dòng này để khi lấy User nó không lôi theo cả list Order gây lỗi
    private List<Order> orders;

    // --- CONSTRUCTOR ---
    public User() {
    }

    // --- GETTERS VÀ SETTERS (PHẦN BẠN THIẾU) ---
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public List<Order> getOrders() {
        return orders;
    }

    public void setOrders(List<Order> orders) {
        this.orders = orders;
    }
}