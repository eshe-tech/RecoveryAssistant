package com.example.recoveryassistant.model;

public class Topic {
    private long id;
    private String title;
    private String credentialType;
    private String description;

    public Topic() {}

    public Topic(long id, String title, String credentialType, String description) {
        this.id = id;
        this.title = title;
        this.credentialType = credentialType;
        this.description = description;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCredentialType() {
        return credentialType;
    }

    public void setCredentialType(String credentialType) {
        this.credentialType = credentialType;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
