package com.craft.order_service.controller;

import com.craft.order_service.model.Customer;
import com.craft.order_service.model.Order;
import com.craft.order_service.service.OrderService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping
    public Order createOrder(@RequestBody Order order) {
        return service.createOrder(order);
    }

    @GetMapping
    public List<Order> getAllOrders() {
        return service.getAllOrders();
    }

    @GetMapping("/customer/{customerId}")
    public List<Order> getOrdersByCustomerId(@PathVariable String customerId) {
        return service.getOrdersByCustomerId(customerId);
    }

    @GetMapping("/{orderId}/customer")
    public Customer getCustomerForOrder(@PathVariable String orderId) {
        return service.getCustomerForOrder(orderId);
    }
}