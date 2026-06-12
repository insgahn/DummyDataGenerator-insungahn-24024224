package com.ssemi.dummydatagenerator.model;

public class Order {
    private String orderId;
    private String sampleId;
    private String customerName;
    private int quantity;
    private OrderStatus status;
    private String createdAt;

    public Order(String orderId, String sampleId, String customerName, int quantity,
                 OrderStatus status, String createdAt) {
        this.orderId = orderId;
        this.sampleId = sampleId;
        this.customerName = customerName;
        this.quantity = quantity;
        this.status = status;
        this.createdAt = createdAt;
    }

    public String getOrderId() { return orderId; }
}
