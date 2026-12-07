package com.craft.order_service.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "orders")
public class Order {
    @Id
    private String id;
    private Double amount;
    private String customerId;
    private String product;

    public Order() {}

    public Order(String id, Double amount, String customerId, String product) {
        this.id = id;
        this.amount = amount;
        this.customerId = customerId;
        this.product = product;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }
    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }
    public String getProduct() { return product; }
    public void setProduct(String product) { this.product = product; }
}