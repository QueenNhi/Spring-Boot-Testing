package com.example.demo.controller;

import com.example.demo.entity.Category;
import com.example.demo.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/categories")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    // ==================== PHẦN GIAO DIỆN (VIEW) ====================

    // 1. Xem danh sách trên web (HTML/JSP)
    // URL: http://localhost:8080/categories
    @GetMapping("")
    public String listCategories(Model model){
        model.addAttribute("products", categoryService.getAllCategories());
        return "product-list";
    }

    // ==================== PHẦN API (CHO POSTMAN) ====================

    // 2. Lấy chi tiết 1 danh mục (GET)
    // URL: http://localhost:8080/categories/1
    @GetMapping("/{id}")
    @ResponseBody
    public ResponseEntity<Category> getCategoryById(@PathVariable Integer id) {
        Category category = categoryService.findById(id);
        if (category == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(category);
    }

    // 3. Thêm mới danh mục (POST)
    // URL: http://localhost:8080/categories
    @PostMapping("")
    @ResponseBody
    public ResponseEntity<Category> createCategory(@RequestBody Category category) {
        // Đặt ID là null để đảm bảo tạo mới
        category.setId(null);
        Category savedCategory = categoryService.save(category);
        return ResponseEntity.ok(savedCategory);
    }

    // 4. Cập nhật danh mục (PUT)
    // URL: http://localhost:8080/categories/1
    @PutMapping("/{id}")
    @ResponseBody
    public ResponseEntity<Category> updateCategory(@PathVariable Integer id, @RequestBody Category categoryDetails) {
        Category category = categoryService.findById(id);

        if (category == null) {
            return ResponseEntity.notFound().build();
        }

        // Cập nhật thông tin
        category.setName(categoryDetails.getName());
        category.setThumbnail(categoryDetails.getThumbnail());

        Category updatedCategory = categoryService.save(category);
        return ResponseEntity.ok(updatedCategory);
    }

    // 5. Xóa danh mục (DELETE)
    // URL: http://localhost:8080/categories/1
    @DeleteMapping("/{id}")
    @ResponseBody
    public ResponseEntity<String> deleteCategory(@PathVariable Integer id) {
        Category category = categoryService.findById(id);

        if (category == null) {
            return ResponseEntity.notFound().build();
        }

        try {
            categoryService.delete(id);
            return ResponseEntity.ok("Đã xóa thành công danh mục ID: " + id);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Không thể xóa (Có thể do ràng buộc dữ liệu).");
        }
    }
}