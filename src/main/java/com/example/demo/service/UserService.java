package com.example.demo.service;

import com.example.demo.entity.User;
import java.util.List;

public interface UserService {
    // Sửa getAllUsers() -> findAll() cho đúng chuẩn
    List<User> findAll();

    // Thêm hàm tìm theo ID
    User findById(Integer id);

    // Sửa saveUser() -> save() cho ngắn gọn
    User save(User user);

    // Thêm hàm xóa
    void delete(Integer id);
}