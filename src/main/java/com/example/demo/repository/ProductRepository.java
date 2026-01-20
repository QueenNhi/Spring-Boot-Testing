package com.example.demo.repository;

import com.example.demo.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal; // Nhớ import cái này vì Product dùng BigDecimal
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {

    // --- 1. FIX: Tìm theo ID Danh mục ---
    // Nên dùng dấu gạch dưới (_) để Spring hiểu rõ là tìm theo field "id" của object "category"
    List<Product> findByCategory_Id(Integer categoryId);

    // --- 2. THÊM: Tìm kiếm theo tên sản phẩm (Gần đúng) ---
    // Ví dụ: Tìm "iphone" sẽ ra "iPhone 15", "Ốp iPhone"... (Không phân biệt hoa thường)
    List<Product> findByNameContainingIgnoreCase(String name);

    // --- 3. THÊM: Lọc theo khoảng giá ---
    // Ví dụ: Tìm sản phẩm từ 5 triệu đến 10 triệu
    List<Product> findByPriceBetween(BigDecimal minPrice, BigDecimal maxPrice);

    // --- 4. THÊM: Top sản phẩm xem nhiều nhất (Gợi ý cho trang chủ) ---
    // Lấy 4 sản phẩm có view cao nhất
    List<Product> findTop4ByOrderByViewDesc();

    // --- 5. THÊM: Sắp xếp giá tăng dần/giảm dần ---
    List<Product> findByOrderByPriceAsc();  // Giá rẻ -> đắt
    List<Product> findByOrderByPriceDesc(); // Giá đắt -> rẻ

    // --- 6. Nâng cao: Vừa tìm theo Danh mục, vừa lọc giá ---
    List<Product> findByCategory_IdAndPriceBetween(Integer categoryId, BigDecimal min, BigDecimal max);
}