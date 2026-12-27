package com.ai.GitHubRepositoryAnalyzer.Controller;




import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ai.GitHubRepositoryAnalyzer.Service.GitHubRepositoryService;
import com.ai.GitHubRepositoryAnalyzer.dto.ActivityResponse;
import com.ai.GitHubRepositoryAnalyzer.dto.BranchResponse;
import com.ai.GitHubRepositoryAnalyzer.dto.CommitResponse;
import com.ai.GitHubRepositoryAnalyzer.dto.ContributorResponse;
import com.ai.GitHubRepositoryAnalyzer.dto.IssueResponse;
import com.ai.GitHubRepositoryAnalyzer.dto.LanguageResponse;
import com.ai.GitHubRepositoryAnalyzer.dto.PullRequestResponse;
import com.ai.GitHubRepositoryAnalyzer.dto.RepositoryResponse;

@RestController
@RequestMapping("/api/repositories")
@CrossOrigin(origins = "*")
public class GitHubRepositoryController {

    private final GitHubRepositoryService repositoryService;

    public GitHubRepositoryController(GitHubRepositoryService repositoryService) {
        this.repositoryService = repositoryService;
    }

    @GetMapping("/analyze")
    public RepositoryResponse analyzeRepository(
            @RequestParam String owner,
            @RequestParam String repository) {

        return repositoryService.analyzeRepository(owner, repository);
    }

    @GetMapping("/contributors")
    public List<ContributorResponse> getContributors(
            @RequestParam String owner,
            @RequestParam String repository) {

        return repositoryService.getContributors(owner, repository);
    }
    @GetMapping("/commits")
    public List<CommitResponse> getCommits(
            @RequestParam String owner,
            @RequestParam String repository) {

        return repositoryService.getCommits(owner, repository);
    }
 // 4. Language Analysis
    @GetMapping("/languages")
    public List<LanguageResponse> getLanguages(
            @RequestParam String owner,
            @RequestParam String repository) {

        return repositoryService.getLanguages(owner, repository);
    }
 // 5. Branch Analysis
    @GetMapping("/branches")
    public List<BranchResponse> getBranches(
            @RequestParam String owner,
            @RequestParam String repository) {

        return repositoryService.getBranches(owner, repository);
    }
 // 6. Issue Analysis
    @GetMapping("/issues")
    public List<IssueResponse> getIssues(
            @RequestParam String owner,
            @RequestParam String repository) {

        return repositoryService.getIssues(owner, repository);
    }
    @GetMapping("/pull-requests")
    public List<PullRequestResponse> getPullRequests(
            @RequestParam String owner,
            @RequestParam String repository) {

        return repositoryService.getPullRequests(owner, repository);
    }
    @GetMapping("/activity")
    public List<ActivityResponse> getRepositoryActivity(
            @RequestParam String owner,
            @RequestParam String repository) {

        return repositoryService.getRepositoryActivity(owner, repository);
    }
}

