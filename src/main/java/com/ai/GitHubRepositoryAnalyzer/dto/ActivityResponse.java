package com.ai.GitHubRepositoryAnalyzer.dto;



public class ActivityResponse {

    private String activityType;
    private String actor;
    private String branch;
    private String commitMessage;
    private String activityDate;

    public ActivityResponse() {
    }

    public ActivityResponse(String activityType, String actor,
                            String branch, String commitMessage,
                            String activityDate) {
        this.activityType = activityType;
        this.actor = actor;
        this.branch = branch;
        this.commitMessage = commitMessage;
        this.activityDate = activityDate;
    }

    public String getActivityType() {
        return activityType;
    }

    public void setActivityType(String activityType) {
        this.activityType = activityType;
    }

    public String getActor() {
        return actor;
    }

    public void setActor(String actor) {
        this.actor = actor;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public String getCommitMessage() {
        return commitMessage;
    }

    public void setCommitMessage(String commitMessage) {
        this.commitMessage = commitMessage;
    }

    public String getActivityDate() {
        return activityDate;
    }

    public void setActivityDate(String activityDate) {
        this.activityDate = activityDate;
    }
}