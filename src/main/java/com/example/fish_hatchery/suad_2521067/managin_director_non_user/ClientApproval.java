package com.example.fish_hatchery.suad_2521067.managin_director_non_user;

import com.example.fish_hatchery.suad_2521067.user.Client;

import java.io.Serializable;

public class ClientApproval extends Client {
    private final String name;
    private final String phone;
    private final String district;
    private boolean approved;

    public ClientApproval(String name, String phone, String district, boolean approved) {
        super(name, phone);
        this.name = name;
        this.phone = phone;
        this.district = district;
        this.approved = approved;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getDistrict() {
        return district;
    }

    public boolean isApproved() {
        return approved;
    }


    public void setApproved(boolean approved) {
        this.approved = approved;
    }


    @Override
    public String toString() {
        return "ClientApproval{" +
                "approved=" + approved +
                ", district='" + district + '\'' +
                ", phone='" + phone + '\'' +
                ", name='" + name + '\'' +
                '}';
    }
}
