package com.ai.GitHubRepositoryAnalyzer.dto;

public class IssueResponse {

    private int issueNumber;
    private String issueTitle;
    private String issueDescription;
    private String createdBy;
    private String issueState;
    private String createdAt;

    public IssueResponse() {
    }

    public IssueResponse(int issueNumber, String issueTitle,
                         String issueDescription, String createdBy,
                         String issueState, String createdAt) {
        this.issueNumber = issueNumber;
        this.issueTitle = issueTitle;
        this.issueDescription = issueDescription;
        this.createdBy = createdBy;
        this.issueState = issueState;
        this.createdAt = createdAt;
    }

    public int getIssueNumber() {
        return issueNumber;
    }

    public void setIssueNumber(int issueNumber) {
        this.issueNumber = issueNumber;
    }

    public String getIssueTitle() {
        return issueTitle;
    }

    public void setIssueTitle(String issueTitle) {
        this.issueTitle = issueTitle;
    }

    public String getIssueDescription() {
        return issueDescription;
    }

    public void setIssueDescription(String issueDescription) {
        this.issueDescription = issueDescription;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public String getIssueState() {
        return issueState;
    }

    public void setIssueState(String issueState) {
        this.issueState = issueState;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }
}