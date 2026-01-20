package com.example.demo.service;

import com.example.demo.entity.Category;
import com.example.demo.repository.CategoryRepository;
import java.util.Optional;

import java.util.List;

public interface CategoryService {
    List<Category> getAllCategories();
    // Sửa void thành Category tại đây:
    Category saveCategory(Category category);

    // Các hàm bạn đã có
    List<Category> findAll();
    Category findById(Integer id);
    Category save(Category category);
    void delete(Integer id);
}

