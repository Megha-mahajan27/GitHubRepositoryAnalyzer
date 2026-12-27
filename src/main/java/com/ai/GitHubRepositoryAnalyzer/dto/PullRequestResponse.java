package com.ai.GitHubRepositoryAnalyzer.dto;



public class PullRequestResponse {

    private int pullRequestNumber;
    private String pullRequestTitle;
    private String pullRequestDescription;
    private String createdBy;
    private String pullRequestState;
    private boolean merged;
    private String createdAt;

    public PullRequestResponse() {
    }

    public PullRequestResponse(int pullRequestNumber,
                               String pullRequestTitle,
                               String pullRequestDescription,
                               String createdBy,
                               String pullRequestState,
                               boolean merged,
                               String createdAt) {
        this.pullRequestNumber = pullRequestNumber;
        this.pullRequestTitle = pullRequestTitle;
        this.pullRequestDescription = pullRequestDescription;
        this.createdBy = createdBy;
        this.pullRequestState = pullRequestState;
        this.merged = merged;
        this.createdAt = createdAt;
    }

    public int getPullRequestNumber() {
        return pullRequestNumber;
    }

    public void setPullRequestNumber(int pullRequestNumber) {
        this.pullRequestNumber = pullRequestNumber;
    }

    public String getPullRequestTitle() {
        return pullRequestTitle;
    }

    public void setPullRequestTitle(String pullRequestTitle) {
        this.pullRequestTitle = pullRequestTitle;
    }

    public String getPullRequestDescription() {
        return pullRequestDescription;
    }

    public void setPullRequestDescription(String pullRequestDescription) {
        this.pullRequestDescription = pullRequestDescription;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public String getPullRequestState() {
        return pullRequestState;
    }

    public void setPullRequestState(String pullRequestState) {
        this.pullRequestState = pullRequestState;
    }

    public boolean isMerged() {
        return merged;
    }

    public void setMerged(boolean merged) {
        this.merged = merged;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }
}