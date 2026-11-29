
package com.example.fish_hatchery.nihal_2520920.finance_manager_nonuser;

import java.time.LocalDate;

public class PurchaseExpenseRequest {

    private String requestId;
    private String requestType;
    private String category;
    private String requesterName;
    private double amount;
    private LocalDate requestDate;
    private String priority;
    private String status;
    private String description;

    public PurchaseExpenseRequest(String requestId, String requestType,
                                  String category, String requesterName,
                                  double amount, LocalDate requestDate,
                                  String priority, String status,
                                  String description) {

        this.requestId = requestId;
        this.requestType = requestType;
        this.category = category;
        this.requesterName = requesterName;
        this.amount = amount;
        this.requestDate = requestDate;
        this.priority = priority;
        this.status = status;
        this.description = description;
    }

    public String getRequestId() {
        return requestId;
    }

    public String getRequestType() {
        return requestType;
    }

    public String getCategory() {
        return category;
    }

    public String getRequesterName() {
        return requesterName;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDate getRequestDate() {
        return requestDate;
    }

    public String getPriority() {
        return priority;
    }

    public String getStatus() {
        return status;
    }

    public String getDescription() {
        return description;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Request ID: " + requestId + ", Request Type: " + requestType + ", Category: " + category +
                ", Requester: " + requesterName + ", Amount: " + amount + ", Request Date: " + requestDate +
                ", Priority: " + priority + ", Status: " + status + ", Description: " + description + "}";
    }
}
