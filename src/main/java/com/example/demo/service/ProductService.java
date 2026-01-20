package com.example.demo.service;

import com.example.demo.entity.Product;
import java.util.List;

public interface ProductService {
    // 1. Các hàm chuẩn (Khớp với Controller)
    List<Product> findAll();
    Product findById(Integer id);
    Product save(Product product);
    void delete(Integer id);

    // 2. Hàm mở rộng (Bạn vừa thêm ở Repository)
    List<Product> findByCategoryId(Integer categoryId);
}