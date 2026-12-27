package com.ai.GitHubRepositoryAnalyzer.dto;


public class RepositoryResponse {

    private String repositoryName;
    private String ownerName;
    private String description;
    private String language;
    private int stars;
    private int forks;
    private int openIssues;
    private String repositoryUrl;

    public RepositoryResponse() {
    }

    public RepositoryResponse(String repositoryName, String ownerName,
                              String description, String language,
                              int stars, int forks, int openIssues,
                              String repositoryUrl) {
        this.repositoryName = repositoryName;
        this.ownerName = ownerName;
        this.description = description;
        this.language = language;
        this.stars = stars;
        this.forks = forks;
        this.openIssues = openIssues;
        this.repositoryUrl = repositoryUrl;
    }

    public String getRepositoryName() {
        return repositoryName;
    }

    public void setRepositoryName(String repositoryName) {
        this.repositoryName = repositoryName;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public int getStars() {
        return stars;
    }

    public void setStars(int stars) {
        this.stars = stars;
    }

    public int getForks() {
        return forks;
    }

    public void setForks(int forks) {
        this.forks = forks;
    }

    public int getOpenIssues() {
        return openIssues;
    }

    public void setOpenIssues(int openIssues) {
        this.openIssues = openIssues;
    }

    public String getRepositoryUrl() {
        return repositoryUrl;
    }

    public void setRepositoryUrl(String repositoryUrl) {
        this.repositoryUrl = repositoryUrl;
    }
}