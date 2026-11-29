package com.example.fish_hatchery.nihal_2520920.feed_inventory_controller_nonuser;

import java.time.LocalDate;

public class FeedExpiry {

    private String feedId;
    private String feedName;
    private String feedType;
    private double quantity;
    private LocalDate expiryDate;
    private String expiryStatus;
    private String remarks;

    public FeedExpiry(String feedId, String feedName, String feedType,
                      double quantity, LocalDate expiryDate,
                      String expiryStatus, String remarks) {

        this.feedId = feedId;
        this.feedName = feedName;
        this.feedType = feedType;
        this.quantity = quantity;
        this.expiryDate = expiryDate;
        this.expiryStatus = expiryStatus;
        this.remarks = remarks;
    }

    public String getFeedId() {
        return feedId;
    }

    public String getFeedName() {
        return feedName;
    }

    public String getFeedType() {
        return feedType;
    }

    public double getQuantity() {
        return quantity;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public String getExpiryStatus() {
        return expiryStatus;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setExpiryStatus(String expiryStatus) {
        this.expiryStatus = expiryStatus;
    }

    @Override
    public String toString() {
        return "FeedExpiry{" +
                "feedId='" + feedId + ", feedName='" + feedName +
                ", feedType='" + feedType + ", quantity=" + quantity +
                ", expiryDate=" + expiryDate + ", expiryStatus='" + expiryStatus +
                ", remarks='" + remarks + '}';
    }
}