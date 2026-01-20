package com.example.demo.service;

import com.example.demo.entity.Order;
import java.util.List;

public interface OrderService {
    List<Order> findAll();
    Order findById(Integer id);
    Order save(Order order);
    void delete(Integer id);
    List<Order> findByUserId(Integer userId);
}