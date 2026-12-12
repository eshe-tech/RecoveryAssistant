package com.example.recoveryassistant.model;

public class Guide {
    private long id;
    private long manufacturerId;
    private long topicId;
    private String title;
    private String summary;
    private String steps;
    private String warning;
    private String sourceUrl;
    private String reviewedOn;
    private String manufacturerName;
    private String topicTitle;

    public Guide() {}

    public Guide(long id, long manufacturerId, long topicId, String title, String summary,
                 String steps, String warning, String sourceUrl, String reviewedOn) {
        this.id = id;
        this.manufacturerId = manufacturerId;
        this.topicId = topicId;
        this.title = title;
        this.summary = summary;
        this.steps = steps;
        this.warning = warning;
        this.sourceUrl = sourceUrl;
        this.reviewedOn = reviewedOn;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getManufacturerId() {
        return manufacturerId;
    }

    public void setManufacturerId(long manufacturerId) {
        this.manufacturerId = manufacturerId;
    }

    public long getTopicId() {
        return topicId;
    }

    public void setTopicId(long topicId) {
        this.topicId = topicId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getSteps() {
        return steps;
    }

    public void setSteps(String steps) {
        this.steps = steps;
    }

    public String getWarning() {
        return warning;
    }

    public void setWarning(String warning) {
        this.warning = warning;
    }

    public String getSourceUrl() {
        return sourceUrl;
    }

    public void setSourceUrl(String sourceUrl) {
        this.sourceUrl = sourceUrl;
    }

    public String getReviewedOn() {
        return reviewedOn;
    }

    public void setReviewedOn(String reviewedOn) {
        this.reviewedOn = reviewedOn;
    }

    public String getManufacturerName() {
        return manufacturerName;
    }

    public void setManufacturerName(String manufacturerName) {
        this.manufacturerName = manufacturerName;
    }

    public String getTopicTitle() {
        return topicTitle;
    }

    public void setTopicTitle(String topicTitle) {
        this.topicTitle = topicTitle;
    }
}
