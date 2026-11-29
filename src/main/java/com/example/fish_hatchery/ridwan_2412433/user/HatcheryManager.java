package com.example.fish_hatchery.ridwan_2412433.user;

public class HatcheryManager {
    private String managerId;
    private String name;
    private String email;
    private String password;
    private String assignedSection;

    public HatcheryManager(String managerId, String name, String email, String password, String assignedSection) {
        this.managerId = managerId;
        this.name = name;
        this.email = email;
        this.password = password;
        this.assignedSection = assignedSection;
    }

    public String getManagerId() {
        return managerId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getAssignedSection() {
        return assignedSection;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
