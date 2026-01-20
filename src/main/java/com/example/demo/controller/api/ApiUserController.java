package com.example.demo.controller.api;

import com.example.demo.entity.User;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users") // Base URL: http://localhost:8080/api/users
public class ApiUserController {

    @Autowired
    private UserService userService;

    // 1. Lấy tất cả (GET)
    // URL: http://localhost:8080/api/users
    @GetMapping("")
    public ResponseEntity<List<User>> getAllUsers() {
        return new ResponseEntity<>(userService.findAll(), HttpStatus.OK);
    }

    // 2. Lấy chi tiết theo ID (GET)
    // URL: http://localhost:8080/api/users/1
    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Integer id) {
        User user = userService.findById(id);
        if (user == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(user, HttpStatus.OK);
    }

    // 3. Tạo mới (POST)
    // URL: http://localhost:8080/api/users
    @PostMapping("")
    public ResponseEntity<User> createUser(@RequestBody User user) {
        user.setId(null); // Đảm bảo ID tự tăng
        User savedUser = userService.save(user);
        return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
    }

    // 4. Cập nhật (PUT)
    // URL: http://localhost:8080/api/users/1
    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Integer id, @RequestBody User userDetails) {
        User currentUser = userService.findById(id);

        if (currentUser == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        // --- ĐÃ SỬA: XÓA DÒNG USERNAME ĐI ---
        // Chỉ cập nhật các trường có thật trong Entity của bạn
        currentUser.setEmail(userDetails.getEmail());
        currentUser.setPassword(userDetails.getPassword());
        currentUser.setRole(userDetails.getRole());

        User updatedUser = userService.save(currentUser);
        return new ResponseEntity<>(updatedUser, HttpStatus.OK);
    }

    // 5. Xóa (DELETE)
    // URL: http://localhost:8080/api/users/1
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Integer id) {
        User user = userService.findById(id);

        if (user == null) {
            return new ResponseEntity<>("User không tồn tại", HttpStatus.NOT_FOUND);
        }

        try {
            userService.delete(id);
            return new ResponseEntity<>("Xóa thành công User ID: " + id, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Không thể xóa (Do dính khóa ngoại)", HttpStatus.BAD_REQUEST);
        }
    }
}