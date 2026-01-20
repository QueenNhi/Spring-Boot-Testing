package com.example.demo.service;

import com.example.demo.entity.OrderItem;
import java.util.List;

public interface OrderItemService {
    List<OrderItem> findAll();
    OrderItem findById(Integer id);
    OrderItem save(OrderItem orderItem);
    void delete(Integer id);
    List<OrderItem> findByOrderId(Integer orderId);
}