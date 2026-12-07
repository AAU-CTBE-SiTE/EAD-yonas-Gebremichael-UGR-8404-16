package com.craft.order_service.service;

import com.craft.order_service.model.Customer;
import com.craft.order_service.model.Order;
import com.craft.order_service.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository repository;
    private final RestClient restClient;

    public OrderService(OrderRepository repository, RestClient restClient) {
        this.repository = repository;
        this.restClient = restClient;
    }

    public Order createOrder(Order order) {
        return repository.save(order);
    }

    public List<Order> getAllOrders() {
        return repository.findAll();
    }

    public List<Order> getOrdersByCustomerId(String customerId) {
        return repository.findByCustomerId(customerId);
    }

    // Calls customer-service via RestClient to answer which customer placed this order
    public Customer getCustomerForOrder(String orderId) {
        Order order = repository.findById(orderId).orElse(null);
        if (order == null) {
            return null;
        }
        return restClient.get()
                .uri("/customers/{id}", order.getCustomerId())
                .retrieve()
                .body(Customer.class);
    }
}