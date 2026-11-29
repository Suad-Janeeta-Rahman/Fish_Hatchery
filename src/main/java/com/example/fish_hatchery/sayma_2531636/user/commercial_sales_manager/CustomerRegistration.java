package com.example.fish_hatchery.sayma_2531636.user.commercial_sales_manager;

public class CustomerRegistration {
    private String customerId;
    private String customerName;
    private String contact;
    private String customerType;

    public CustomerRegistration(String customerId, String customerType, String customerName, String contact) {
        this.customerId = customerId;
        this.customerType = customerType;
        this.customerName = customerName;
        this.contact = contact;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getCustomerType() {
        return customerType;
    }

    public String getContact() {
        return contact;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public void setCustomerType(String customerType) {
        this.customerType = customerType;
    }
}