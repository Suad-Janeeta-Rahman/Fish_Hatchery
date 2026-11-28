package com.example.fish_hatchery.sayma_2531636.user.commercial_sales_manager;


import java.time.LocalDate;

public class CustomerOrder {
    private String orderId ;
    private String customerId;
    private String product;
    private int quantity;
    private LocalDate orderDate;
    private String status;
    private LocalDate timestamp;
    private String remarks ;
    private double unitPrice ;


    public CustomerOrder(String orderId, String customerId, String product, int quantity, LocalDate orderDate, String status, LocalDate timestamp, String remarks, double unitPrice) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.product = product;
        this.quantity = quantity;
        this.orderDate = orderDate;
        this.status = status;
        this.timestamp = timestamp;
        this.remarks = remarks;
        this.unitPrice = unitPrice;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }

    public String getStatus() {
        return status;
    }

    public LocalDate getTimestamp() {
        return timestamp;
    }

    public String getRemarks() {
        return remarks;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public void setProduct(String product) {
        this.product = product;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setOrderDate(LocalDate orderDate) {
        this.orderDate = orderDate;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setTimestamp(LocalDate timestamp) {
        this.timestamp = timestamp;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }
}
