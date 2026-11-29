package com.example.fish_hatchery.suad_2521067.user;

import java.io.Serializable;

public class Managing_Director implements Serializable {
    protected final String mdId;
    protected final String name;

    public Managing_Director(String mdId, String name) {
        this.mdId = mdId;
        this.name = name;
    }

    public String getMdId() {
        return mdId;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Managing_Director{" +
                "mdId='" + mdId + '\'' +
                ", name='" + name + '\'' +
                '}';
    }
}
