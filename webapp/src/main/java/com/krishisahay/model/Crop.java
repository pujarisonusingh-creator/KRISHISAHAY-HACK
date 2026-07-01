package com.krishisahay.model;

public abstract class Crop implements Recommendable {
    protected String type;
    protected String name;

    public Crop(String type, String name) {
        this.type = type;
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public String getName() {
        return name;
    }
}
