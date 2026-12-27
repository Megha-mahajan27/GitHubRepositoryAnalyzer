package com.ai.GitHubRepositoryAnalyzer.dto;



public class BranchResponse {

    private String branchName;
    private String latestCommitSha;
    private boolean protectedBranch;

    public BranchResponse() {
    }

    public BranchResponse(String branchName, String latestCommitSha, boolean protectedBranch) {
        this.branchName = branchName;
        this.latestCommitSha = latestCommitSha;
        this.protectedBranch = protectedBranch;
    }

    public String getBranchName() {
        return branchName;
    }

    public void setBranchName(String branchName) {
        this.branchName = branchName;
    }

    public String getLatestCommitSha() {
        return latestCommitSha;
    }

    public void setLatestCommitSha(String latestCommitSha) {
        this.latestCommitSha = latestCommitSha;
    }

    public boolean isProtectedBranch() {
        return protectedBranch;
    }

    public void setProtectedBranch(boolean protectedBranch) {
        this.protectedBranch = protectedBranch;
    }
}