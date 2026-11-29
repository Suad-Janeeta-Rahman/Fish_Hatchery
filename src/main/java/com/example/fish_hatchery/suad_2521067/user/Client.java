package com.example.fish_hatchery.suad_2521067.user;

import java.io.Serializable;

public class Client implements Serializable {
    protected final String clientId;
    protected final String name;

    public Client(String clientId, String name) {
        this.clientId = clientId;
        this.name = name;
    }

    public String getClientId() {
        return clientId;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Client{" +
                "clientId='" + clientId + '\'' +
                ", name='" + name + '\'' +
                '}';
    }
}
