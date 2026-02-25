package com.example.ecommerce.controller;

import com.example.ecommerce.dto.OrderDTO;
import com.example.ecommerce.entity.orders;
import com.example.ecommerce.service.OrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {

        this.orderService = orderService;
    }

    // place order
    @PostMapping("/place/{userId}")
    public orders placeOrder(@PathVariable Long userId) {

        return orderService.placeOrder(userId);
    }

    // Get orders by user
    @GetMapping("/user/{userId}")
    public List<OrderDTO> getUserOrders(@PathVariable Long userId) {

        return orderService.getOrdersByUser(userId);
    }

    // Get order Details
    @GetMapping("/{orderId}")
    public OrderDTO getOrder(@PathVariable Long orderId) {

        return orderService.getOrderById(orderId);
    }

}
