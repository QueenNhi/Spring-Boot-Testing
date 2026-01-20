package com.example.demo.service.impl;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    // 1. Hàm lấy danh sách (Khớp với Controller gọi findAll)
    @Override
    public List<User> findAll() {
        return userRepository.findAll();
    }

    // 2. Hàm tìm theo ID (Controller cần hàm này để lấy chi tiết và sửa)
    @Override
    public User findById(Integer id) {
        // Tìm user, nếu không thấy thì trả về null
        return userRepository.findById(id).orElse(null);
    }

    // 3. Hàm Lưu/Cập nhật (Khớp với Controller gọi save)
    @Override
    public User save(User user) {
        return userRepository.save(user);
    }

    // 4. Hàm Xóa (Controller cần hàm này để xóa)
    @Override
    public void delete(Integer id) {
        userRepository.deleteById(id);
    }
}