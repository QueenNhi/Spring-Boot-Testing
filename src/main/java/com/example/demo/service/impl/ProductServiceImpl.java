package com.example.demo.service.impl;

import com.example.demo.entity.Product;
import com.example.demo.repository.ProductRepository;
import com.example.demo.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepository;

    // 1. Sửa lại tên hàm thành findAll (cho khớp Interface)
    @Override
    public List<Product> findAll() {
        return productRepository.findAll();
    }

    // 2. Sửa lại tên hàm thành findById
    @Override
    public Product findById(Integer id) {
        return productRepository.findById(id).orElse(null);
    }

    // 3. Sửa lại tên hàm thành save
    @Override
    public Product save(Product product) {
        return productRepository.save(product);
    }

    // 4. Sửa lại tên hàm thành delete
    @Override
    public void delete(Integer id) {
        productRepository.deleteById(id);
    }

    // 5. BỔ SUNG: Hàm tìm theo danh mục (Bạn vừa thêm trong Repository)
    @Override
    public List<Product> findByCategoryId(Integer categoryId) {
        // Gọi hàm findByCategory_Id (có dấu gạch dưới) từ Repository
        return productRepository.findByCategory_Id(categoryId);
    }
}