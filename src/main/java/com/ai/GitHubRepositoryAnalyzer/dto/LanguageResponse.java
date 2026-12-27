package com.ai.GitHubRepositoryAnalyzer.dto;



public class LanguageResponse {

    private String languageName;
    private long bytes;
    private double percentage;

    public LanguageResponse() {
    }

    public LanguageResponse(String languageName, long bytes, double percentage) {
        this.languageName = languageName;
        this.bytes = bytes;
        this.percentage = percentage;
    }

    public String getLanguageName() {
        return languageName;
    }

    public void setLanguageName(String languageName) {
        this.languageName = languageName;
    }

    public long getBytes() {
        return bytes;
    }

    public void setBytes(long bytes) {
        this.bytes = bytes;
    }

    public double getPercentage() {
        return percentage;
    }

    public void setPercentage(double percentage) {
        this.percentage = percentage;
    }
}