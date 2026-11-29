package com.example.fish_hatchery.ridwan_2412433.user;

public class AquaticPathologist {
    private String pathologistId;
    private String name;
    private String email;
    private String password;

    public AquaticPathologist(String pathologistId, String name, String email, String password) {
        this.pathologistId = pathologistId;
        this.name = name;
        this.email = email;
        this.password = password;
    }

    public String getPathologistId() {
        return pathologistId;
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

    public void setEmail(String email) {
        this.email = email;
    }
    public void setPassword(String password) {
        this.password = password;
    }
}
