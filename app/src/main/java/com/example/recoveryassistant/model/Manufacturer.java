package com.example.recoveryassistant.model;

public class Manufacturer {
    private long id;
    private String name;
    private String supportUrl;
    private String description;
    private int iconResId;

    public Manufacturer() {}

    public Manufacturer(long id, String name, String supportUrl, String description, int iconResId) {
        this.id = id;
        this.name = name;
        this.supportUrl = supportUrl;
        this.description = description;
        this.iconResId = iconResId;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSupportUrl() {
        return supportUrl;
    }

    public void setSupportUrl(String supportUrl) {
        this.supportUrl = supportUrl;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getIconResId() {
        return iconResId;
    }

    public void setIconResId(int iconResId) {
        this.iconResId = iconResId;
    }
}
