package com.explainer.controller;

import com.explainer.dto.ChatRequest;
import com.explainer.dto.ChatResponse;
import com.explainer.dto.RepoAnalyzeRequest;
import com.explainer.dto.RepoAnalyzeResponse;
import com.explainer.service.RepositoryAnalyzerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/repo")
@CrossOrigin(origins = "*")
public class RepoController {

    private final RepositoryAnalyzerService repositoryAnalyzerService;

    public RepoController(RepositoryAnalyzerService repositoryAnalyzerService) {
        this.repositoryAnalyzerService = repositoryAnalyzerService;
    }

    @PostMapping("/analyze")
    public ResponseEntity<?> analyzeRepository(@RequestBody RepoAnalyzeRequest request) {
        try {
            // Validate input
            if (request.getRepositoryUrl() == null || request.getRepositoryUrl().isEmpty()) {
                return ResponseEntity.badRequest()
                    .body("Repository URL is required");
            }

            // Extract owner and repo from URL if provided
            String owner = request.getOwner();
            String repo = request.getRepo();

            if ((owner == null || owner.isEmpty()) || (repo == null || repo.isEmpty())) {
                // Try to extract from URL
                String[] parts = extractOwnerRepo(request.getRepositoryUrl());
                if (parts == null) {
                    return ResponseEntity.badRequest()
                        .body("Invalid repository URL format. Use: https://github.com/owner/repo");
                }
                owner = parts[0];
                repo = parts[1];
            }

            RepoAnalyzeResponse response = repositoryAnalyzerService.analyzeRepository(owner, repo);
            return ResponseEntity.ok(response);

        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Error: " + e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Error analyzing repository: " + e.getMessage());
        }
    }

    @PostMapping("/chat")
    public ResponseEntity<?> chatAboutRepository(@RequestBody ChatRequest request) {
        try {
            // Validate input
            if (request.getOwner() == null || request.getOwner().isEmpty() ||
                request.getRepo() == null || request.getRepo().isEmpty() ||
                request.getMessage() == null || request.getMessage().isEmpty()) {
                return ResponseEntity.badRequest()
                    .body("Owner, repo, and message are required");
            }

            long startTime = System.currentTimeMillis();
            String response = repositoryAnalyzerService.chatAboutRepository(
                request.getOwner(),
                request.getRepo(),
                request.getMessage()
            );
            long responseTime = System.currentTimeMillis() - startTime;

            ChatResponse chatResponse = ChatResponse.builder()
                .message(response)
                .owner(request.getOwner())
                .repo(request.getRepo())
                .responseTime(responseTime)
                .build();

            return ResponseEntity.ok(chatResponse);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Error: " + e.getMessage());
        }
    }

    private String[] extractOwnerRepo(String url) {
        // Handle various URL formats
        String cleanUrl = url.trim().toLowerCase();

        if (cleanUrl.startsWith("https://github.com/") || cleanUrl.startsWith("http://github.com/")) {
            cleanUrl = cleanUrl.replace("https://github.com/", "")
                              .replace("http://github.com/", "");
        } else if (cleanUrl.startsWith("github.com/")) {
            cleanUrl = cleanUrl.replace("github.com/", "");
        }

        // Remove .git suffix if present
        if (cleanUrl.endsWith(".git")) {
            cleanUrl = cleanUrl.substring(0, cleanUrl.length() - 4);
        }

        String[] parts = cleanUrl.split("/");
        if (parts.length >= 2) {
            return new String[]{parts[0], parts[1]};
        }

        return null;
    }
}
