package com.ai.GitHubRepositoryAnalyzer.dto;


public class ContributorResponse {

    private String username;
    private String profileUrl;
    private String avatarUrl;
    private int contributions;

    public ContributorResponse() {
    }

    public ContributorResponse(String username, String profileUrl,
                               String avatarUrl, int contributions) {
        this.username = username;
        this.profileUrl = profileUrl;
        this.avatarUrl = avatarUrl;
        this.contributions = contributions;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getProfileUrl() {
        return profileUrl;
    }

    public void setProfileUrl(String profileUrl) {
        this.profileUrl = profileUrl;
    }

    public String getAvatarUrl() {
        return avatarUrl;
    }

    public void setAvatarUrl(String avatarUrl) {
        this.avatarUrl = avatarUrl;
    }

    public int getContributions() {
        return contributions;
    }

    public void setContributions(int contributions) {
        this.contributions = contributions;
    }
}