package com.example.demo.controller.api;

import com.example.demo.entity.Category;
import com.example.demo.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // Đánh dấu đây là API trả về JSON
@RequestMapping("/api/categories") // Đường dẫn gốc cho các request
public class ApiCategoriesController {

    @Autowired
    private CategoryService categoryService; // Kết nối với tầng Service

    // 1. Lấy danh sách (Dùng để kiểm tra sau khi seed)
    @GetMapping("")
    public ResponseEntity<List<Category>> getAllCategories() {
        return new ResponseEntity<>(categoryService.getAllCategories(), HttpStatus.OK);
    }

    // 2. Thêm mới dữ liệu (Đây là hàm dùng để SEED dữ liệu từ Postman)
    @PostMapping("/") // Khớp với URL: http://localhost:8081/api/categories/
    public ResponseEntity<Category> createCategory(@RequestBody Category category) {
        // @RequestBody giúp lấy dữ liệu JSON từ Postman và chuyển thành đối tượng Category
        Category savedCategory = categoryService.saveCategory(category);
        return new ResponseEntity<>(savedCategory, HttpStatus.CREATED); // Trả về mã 201 thành công
    }
}