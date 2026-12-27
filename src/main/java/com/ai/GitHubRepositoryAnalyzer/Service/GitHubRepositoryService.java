package com.ai.GitHubRepositoryAnalyzer.Service;


import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.HttpStatusCodeException;

import com.ai.GitHubRepositoryAnalyzer.dto.RepositoryResponse;
import com.ai.GitHubRepositoryAnalyzer.dto.ContributorResponse;
import com.ai.GitHubRepositoryAnalyzer.dto.IssueResponse;
import com.ai.GitHubRepositoryAnalyzer.dto.CommitResponse;
import com.ai.GitHubRepositoryAnalyzer.dto.LanguageResponse;
import com.ai.GitHubRepositoryAnalyzer.dto.PullRequestResponse;
import com.ai.GitHubRepositoryAnalyzer.dto.ActivityResponse;
import com.ai.GitHubRepositoryAnalyzer.dto.BranchResponse;

import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

@Service
public class GitHubRepositoryService {

    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper;

    public GitHubRepositoryService() {
        this.restTemplate = new RestTemplate();
        this.objectMapper = new ObjectMapper();
    }

    // 1. Repository Analysis
    public RepositoryResponse analyzeRepository(String owner, String repository) {

        String url = "https://api.github.com/repos/" + owner + "/" + repository;
        String response = restTemplate.getForObject(url, String.class);

        try {
            JsonNode json = objectMapper.readTree(response);

            RepositoryResponse result = new RepositoryResponse();

            result.setRepositoryName(json.get("name").asText());
            result.setOwnerName(json.get("owner").get("login").asText());

            result.setDescription(json.get("description").isNull()
                    ? "No description available"
                    : json.get("description").asText());

            result.setLanguage(json.get("language").isNull()
                    ? "Not specified"
                    : json.get("language").asText());

            result.setStars(json.get("stargazers_count").asInt());
            result.setForks(json.get("forks_count").asInt());
            result.setOpenIssues(json.get("open_issues_count").asInt());
            result.setRepositoryUrl(json.get("html_url").asText());

            return result;

        } catch (Exception e) {
            throw new RuntimeException(
                    "Failed to analyze GitHub repository: " + e.getMessage());
        }
    }

    // 2. Contributors Analysis
    public List<ContributorResponse> getContributors(
            String owner, String repository) {

        String url = "https://api.github.com/repos/" + owner + "/" + repository
                + "/contributors?per_page=100";

        String response = restTemplate.getForObject(url, String.class);

        try {
            JsonNode contributors = objectMapper.readTree(response);

            List<ContributorResponse> result = new ArrayList<>();

            for (JsonNode contributor : contributors) {

                ContributorResponse contributorResponse = new ContributorResponse();

                contributorResponse.setUsername(contributor.get("login").asText());
                contributorResponse.setProfileUrl(contributor.get("html_url").asText());
                contributorResponse.setAvatarUrl(contributor.get("avatar_url").asText());
                contributorResponse.setContributions(
                        contributor.get("contributions").asInt());

                result.add(contributorResponse);
            }

            return result;

        } catch (Exception e) {
            throw new RuntimeException(
                    "Failed to fetch contributors: " + e.getMessage());
        }
    }

    // 3. Commit Analysis
    public List<CommitResponse> getCommits(
            String owner, String repository) {

        String url = "https://api.github.com/repos/" + owner + "/" + repository
                + "/commits?per_page=20";

        String response;

        try {
            response = restTemplate.getForObject(url, String.class);

        } catch (HttpStatusCodeException e) {
            throw new RuntimeException(
                    "GitHub API Error: " + e.getStatusCode()
                            + " - " + e.getResponseBodyAsString());
        }

        try {
            JsonNode commits = objectMapper.readTree(response);

            List<CommitResponse> result = new ArrayList<>();

            for (JsonNode commitNode : commits) {

                CommitResponse commitResponse = new CommitResponse();

                commitResponse.setCommitSha(commitNode.get("sha").asText());

                JsonNode commit = commitNode.get("commit");

                commitResponse.setAuthorName(
                        commit.get("author").get("name").asText());

                commitResponse.setCommitMessage(
                        commit.get("message").asText());

                commitResponse.setCommitDate(
                        commit.get("author").get("date").asText());

                result.add(commitResponse);
            }

            return result;

        } catch (Exception e) {
            throw new RuntimeException(
                    "Failed to fetch commits: " + e.getMessage());
        }
    }

    // 4. Language Analysis
    public List<LanguageResponse> getLanguages(
            String owner, String repository) {

        String url = "https://api.github.com/repos/" + owner + "/" + repository
                + "/languages";

        String response = restTemplate.getForObject(url, String.class);

        try {
            Map<String, Object> languages =
                    objectMapper.readValue(response, Map.class);

            long totalBytes = 0;

            for (Object value : languages.values()) {
                totalBytes += ((Number) value).longValue();
            }

            List<LanguageResponse> result = new ArrayList<>();

            for (Map.Entry<String, Object> entry : languages.entrySet()) {

                String languageName = entry.getKey();
                long bytes = ((Number) entry.getValue()).longValue();

                double percentage = totalBytes == 0
                        ? 0.0
                        : (bytes * 100.0) / totalBytes;

                result.add(new LanguageResponse(
                        languageName, bytes, percentage));
            }

            return result;

        } catch (Exception e) {
            throw new RuntimeException(
                    "Failed to fetch languages: " + e.getMessage());
        }
    }

    // 5. Branch Analysis
    public List<BranchResponse> getBranches(
            String owner, String repository) {

        String url = "https://api.github.com/repos/" + owner + "/" + repository
                + "/branches?per_page=100";

        String response = restTemplate.getForObject(url, String.class);

        try {
            JsonNode branches = objectMapper.readTree(response);

            List<BranchResponse> result = new ArrayList<>();

            for (JsonNode branch : branches) {

                BranchResponse branchResponse = new BranchResponse();

                branchResponse.setBranchName(
                        branch.get("name").asText());

                branchResponse.setLatestCommitSha(
                        branch.get("commit").get("sha").asText());

                branchResponse.setProtectedBranch(
                        branch.get("protected").asBoolean());

                result.add(branchResponse);
            }

            return result;

        } catch (Exception e) {
            throw new RuntimeException(
                    "Failed to fetch branches: " + e.getMessage());
        }
        
    }
 // 6. Issue Analysis
    public List<IssueResponse> getIssues(String owner, String repository) {

        String url = "https://api.github.com/repos/" + owner + "/"
                + repository + "/issues?state=all&per_page=100";

        String response = restTemplate.getForObject(url, String.class);

        List<IssueResponse> issueList = new ArrayList<>();

        try {
            JsonNode root = objectMapper.readTree(response);

            for (JsonNode issue : root) {

                // Exclude pull requests
                if (issue.has("pull_request")) {
                    continue;
                }

                int issueNumber = issue.get("number").asInt();
                String issueTitle = issue.get("title").asText();

                String issueDescription = "";

                if (issue.has("body") && !issue.get("body").isNull()) {
                    issueDescription = issue.get("body").asText();
                }

                String createdBy = issue.get("user").get("login").asText();
                String issueState = issue.get("state").asText();
                String createdAt = issue.get("created_at").asText();

                IssueResponse issueResponse = new IssueResponse(
                        issueNumber,
                        issueTitle,
                        issueDescription,
                        createdBy,
                        issueState,
                        createdAt
                );

                issueList.add(issueResponse);
            }

        } catch (Exception e) {
            throw new RuntimeException("Failed to analyze repository issues", e);
        }

        return issueList;
    }
    public List<PullRequestResponse> getPullRequests(String owner, String repository) {

        String url = "https://api.github.com/repos/" + owner + "/"
                + repository + "/pulls?state=all&per_page=100";

        String response = restTemplate.getForObject(url, String.class);

        List<PullRequestResponse> pullRequestList = new ArrayList<>();

        try {
            JsonNode root = objectMapper.readTree(response);

            for (JsonNode pullRequest : root) {

                int pullRequestNumber = pullRequest.get("number").asInt();

                String pullRequestTitle = pullRequest.get("title").asText();

                String pullRequestDescription = "";

                if (pullRequest.has("body") && !pullRequest.get("body").isNull()) {
                    pullRequestDescription = pullRequest.get("body").asText();
                }

                String createdBy = pullRequest.get("user").get("login").asText();

                String pullRequestState = pullRequest.get("state").asText();

                boolean merged = !pullRequest.get("merged_at").isNull();

                String createdAt = pullRequest.get("created_at").asText();

                PullRequestResponse pullRequestResponse = new PullRequestResponse(
                        pullRequestNumber,
                        pullRequestTitle,
                        pullRequestDescription,
                        createdBy,
                        pullRequestState,
                        merged,
                        createdAt
                );

                pullRequestList.add(pullRequestResponse);
            }

        } catch (Exception e) {
            throw new RuntimeException("Failed to analyze repository pull requests", e);
        }

        return pullRequestList;
    }
    public List<ActivityResponse> getRepositoryActivity(String owner, String repository) {

        String url = "https://api.github.com/repos/" + owner + "/"
                + repository + "/events?per_page=100";

        String response = restTemplate.getForObject(url, String.class);

        List<ActivityResponse> activityList = new ArrayList<>();

        try {
            JsonNode root = objectMapper.readTree(response);

            for (JsonNode event : root) {

                String activityType = event.get("type").asText();

                String actor = event.get("actor").get("login").asText();

                String branch = "";

                String commitMessage = "";

                JsonNode payload = event.get("payload");

                if (payload.has("ref") && !payload.get("ref").isNull()) {
                    branch = payload.get("ref").asText();
                }

                if (payload.has("head_commit")
                        && !payload.get("head_commit").isNull()) {

                    commitMessage = payload.get("head_commit")
                            .get("message").asText();
                }

                String activityDate = event.get("created_at").asText();

                ActivityResponse activity = new ActivityResponse(
                        activityType,
                        actor,
                        branch,
                        commitMessage,
                        activityDate
                );

                activityList.add(activity);
            }

        } catch (Exception e) {
            throw new RuntimeException("Failed to analyze repository activity", e);
        }

        return activityList;
    }
}