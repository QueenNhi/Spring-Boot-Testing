package com.example.demo.controller.api;

import com.example.demo.entity.OrderItem;
import com.example.demo.service.OrderItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/order-items")
public class ApiOrderItemController {

    @Autowired
    private OrderItemService orderItemService;

    // 1. Lấy tất cả chi tiết (Admin xem)
    @GetMapping("")
    public ResponseEntity<List<OrderItem>> getAll() {
        return new ResponseEntity<>(orderItemService.findAll(), HttpStatus.OK);
    }

    // 2. Thêm sản phẩm vào đơn hàng (POST)
    @PostMapping("")
    public ResponseEntity<OrderItem> create(@RequestBody OrderItem orderItem) {
        orderItem.setId(null);
        return new ResponseEntity<>(orderItemService.save(orderItem), HttpStatus.CREATED);
    }

    // 3. Lấy tất cả sản phẩm của một đơn hàng cụ thể
    // URL: http://localhost:8080/api/order-items/order/1
    @GetMapping("/order/{orderId}")
    public ResponseEntity<List<OrderItem>> getByOrder(@PathVariable Integer orderId) {
        return new ResponseEntity<>(orderItemService.findByOrderId(orderId), HttpStatus.OK);
    }

    // 4. Xóa một sản phẩm khỏi đơn hàng
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Integer id) {
        orderItemService.delete(id);
        return new ResponseEntity<>("Deleted OrderItem ID: " + id, HttpStatus.OK);
    }
}