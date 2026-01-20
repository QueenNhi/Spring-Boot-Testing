package com.example.demo.controller.api;

import com.example.demo.entity.Product;
import com.example.demo.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products") // Base URL: http://localhost:8080/api/products
public class ApiProductController {

    @Autowired
    private ProductService productService;

    // 1. Lấy tất cả sản phẩm (GET)
    // URL: http://localhost:8080/api/products
    @GetMapping("")
    public ResponseEntity<List<Product>> getAllProducts() {
        // Sửa getAllProducts -> findAll cho khớp với Service
        return new ResponseEntity<>(productService.findAll(), HttpStatus.OK);
    }

    // 2. Lấy chi tiết sản phẩm (GET)
    // URL: http://localhost:8080/api/products/1
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Integer id) {
        Product product = productService.findById(id);
        if (product == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(product, HttpStatus.OK);
    }

    // 3. Tạo mới sản phẩm (POST)
    // URL: http://localhost:8080/api/products
    @PostMapping("")
    public ResponseEntity<Product> createProduct(@RequestBody Product product) {
        product.setId(null); // Đảm bảo tạo mới, không đè ID cũ
        // Sửa saveProduct -> save cho khớp với Service
        Product savedProduct = productService.save(product);
        return new ResponseEntity<>(savedProduct, HttpStatus.CREATED);
    }

    // 4. Cập nhật sản phẩm (PUT)
    // URL: http://localhost:8080/api/products/1
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Integer id, @RequestBody Product productDetails) {
        Product currentProduct = productService.findById(id);

        if (currentProduct == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        // Cập nhật thông tin từ JSON gửi lên
        currentProduct.setName(productDetails.getName());
        currentProduct.setPrice(productDetails.getPrice());
        currentProduct.setDescription(productDetails.getDescription());
        currentProduct.setQuantity(productDetails.getQuantity());
        currentProduct.setView(productDetails.getView());

        // Nếu có gửi kèm category mới thì cập nhật luôn
        if (productDetails.getCategory() != null) {
            currentProduct.setCategory(productDetails.getCategory());
        }

        Product updatedProduct = productService.save(currentProduct);
        return new ResponseEntity<>(updatedProduct, HttpStatus.OK);
    }

    // 5. Xóa sản phẩm (DELETE)
    // URL: http://localhost:8080/api/products/1
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable Integer id) {
        Product product = productService.findById(id);

        if (product == null) {
            return new ResponseEntity<>("Sản phẩm không tồn tại", HttpStatus.NOT_FOUND);
        }

        productService.delete(id);
        return new ResponseEntity<>("Đã xóa sản phẩm ID: " + id, HttpStatus.OK);
    }

    // 6. (MỞ RỘNG) Lọc sản phẩm theo ID danh mục
    // URL: http://localhost:8080/api/products/category/1
    @GetMapping("/category/{categoryId}")
    public ResponseEntity<List<Product>> getProductsByCategory(@PathVariable Integer categoryId) {
        return new ResponseEntity<>(productService.findByCategoryId(categoryId), HttpStatus.OK);
    }
}