package com.example.demo.service.impl;

import com.example.demo.entity.OrderItem;
import com.example.demo.repository.OrderItemRepository;
import com.example.demo.service.OrderItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class OrderItemServiceImpl implements OrderItemService {

    @Autowired
    private OrderItemRepository orderItemRepository;

    @Override
    public List<OrderItem> findAll() { return orderItemRepository.findAll(); }

    @Override
    public OrderItem findById(Integer id) { return orderItemRepository.findById(id).orElse(null); }

    @Override
    public OrderItem save(OrderItem orderItem) { return orderItemRepository.save(orderItem); }

    @Override
    public void delete(Integer id) { orderItemRepository.deleteById(id); }

    @Override
    public List<OrderItem> findByOrderId(Integer orderId) {
        return orderItemRepository.findByOrder_Id(orderId);
    }
}