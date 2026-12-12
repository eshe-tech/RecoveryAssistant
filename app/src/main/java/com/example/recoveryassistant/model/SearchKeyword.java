package com.example.recoveryassistant.model;

public class SearchKeyword {
    private long id;
    private long guideId;
    private String keyword;

    public SearchKeyword() {}

    public SearchKeyword(long id, long guideId, String keyword) {
        this.id = id;
        this.guideId = guideId;
        this.keyword = keyword;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getGuideId() {
        return guideId;
    }

    public void setGuideId(long guideId) {
        this.guideId = guideId;
    }

    public String getKeyword() {
        return keyword;
    }

    public void setKeyword(String keyword) {
        this.keyword = keyword;
    }
}
