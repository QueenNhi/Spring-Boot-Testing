package com.example.demo.entity;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties; // Import cái này

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 128)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    private BigDecimal price;
    private Integer quantity;
    private Integer view;

    @ManyToOne
    @JoinColumn(name = "category_id")
    // Dòng này quan trọng: Ngăn chặn lỗi vòng lặp vô tận khi Product gọi Category
    @JsonIgnoreProperties("products")
    private Category category;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    // --- CONSTRUCTOR ---
    public Product() {
        // Tự động set thời gian tạo lúc khởi tạo
        this.createdAt = LocalDateTime.now();
        this.view = 0; // Mặc định lượt xem là 0
    }

    // --- GETTERS & SETTERS ĐẦY ĐỦ ---
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    public Integer getView() { return view; }
    public void setView(Integer view) { this.view = view; }

    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}