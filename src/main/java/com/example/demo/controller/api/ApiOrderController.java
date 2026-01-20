package com.example.demo.controller.api;

import com.example.demo.entity.Order;
import com.example.demo.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class ApiOrderController {

    @Autowired
    private OrderService orderService;

    // 1. Lấy tất cả đơn hàng
    @GetMapping("")
    public ResponseEntity<List<Order>> getAllOrders() {
        return new ResponseEntity<>(orderService.findAll(), HttpStatus.OK);
    }

    // 2. Lấy chi tiết 1 đơn hàng theo ID
    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrderById(@PathVariable Integer id) {
        Order order = orderService.findById(id);
        if (order == null) return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(order, HttpStatus.OK);
    }

    // 3. Tạo mới đơn hàng
    @PostMapping("")
    public ResponseEntity<Order> createOrder(@RequestBody Order order) {
        order.setId(null); // Đảm bảo luôn là tạo mới
        Order savedOrder = orderService.save(order);
        return new ResponseEntity<>(savedOrder, HttpStatus.CREATED);
    }

    // 4. Cập nhật đơn hàng (Sửa trạng thái, mã code...)
    @PutMapping("/{id}")
    public ResponseEntity<Order> updateOrder(@PathVariable Integer id, @RequestBody Order orderDetails) {
        Order currentOrder = orderService.findById(id);
        if (currentOrder == null) return new ResponseEntity<>(HttpStatus.NOT_FOUND);

        currentOrder.setCode(orderDetails.getCode());
        currentOrder.setStatus(orderDetails.getStatus());
        // Có thể cập nhật thêm User nếu cần
        if (orderDetails.getUser() != null) currentOrder.setUser(orderDetails.getUser());

        return new ResponseEntity<>(orderService.save(currentOrder), HttpStatus.OK);
    }

    // 5. Xóa đơn hàng
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteOrder(@PathVariable Integer id) {
        if (orderService.findById(id) == null) return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        orderService.delete(id);
        return new ResponseEntity<>("Đã xóa đơn hàng ID: " + id, HttpStatus.OK);
    }
}