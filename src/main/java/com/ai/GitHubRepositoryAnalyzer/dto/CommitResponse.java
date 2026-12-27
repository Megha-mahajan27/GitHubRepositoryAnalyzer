package com.ai.GitHubRepositoryAnalyzer.dto;


public class CommitResponse {

    private String commitSha;
    private String authorName;
    private String commitMessage;
    private String commitDate;

    public CommitResponse() {
    }

    public CommitResponse(String commitSha, String authorName,
                          String commitMessage, String commitDate) {
        this.commitSha = commitSha;
        this.authorName = authorName;
        this.commitMessage = commitMessage;
        this.commitDate = commitDate;
    }

    public String getCommitSha() {
        return commitSha;
    }

    public void setCommitSha(String commitSha) {
        this.commitSha = commitSha;
    }

    public String getAuthorName() {
        return authorName;
    }

    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }

    public String getCommitMessage() {
        return commitMessage;
    }

    public void setCommitMessage(String commitMessage) {
        this.commitMessage = commitMessage;
    }

    public String getCommitDate() {
        return commitDate;
    }

    public void setCommitDate(String commitDate) {
        this.commitDate = commitDate;
    }
}