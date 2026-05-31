package com.explainer.service;

import com.explainer.dto.RepoAnalyzeResponse;
import com.explainer.util.PromptBuilder;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@Service
public class RepositoryAnalyzerService {

    private final GitHubService gitHubService;
    private final OllamaService ollamaService;

    public RepositoryAnalyzerService(GitHubService gitHubService, OllamaService ollamaService) {
        this.gitHubService = gitHubService;
        this.ollamaService = ollamaService;
    }

    public RepoAnalyzeResponse analyzeRepository(String owner, String repo) {
        long startTime = System.currentTimeMillis();

        // Verify repository exists
        if (!gitHubService.repositoryExists(owner, repo)) {
            throw new RuntimeException("Repository not found: " + owner + "/" + repo);
        }

        try {
            // Fetch files
            Map<String, String> files = gitHubService.fetchRepositoryFiles(owner, repo);

            if (files.isEmpty()) {
                throw new RuntimeException("No files found in repository");
            }

            // Get description
            String description = gitHubService.getRepositoryDescription(owner, repo);

            // Prepare content for AI analysis
            String fileContent = prepareFileContent(files);

            // Generate explanations using Ollama
            String explanation = ollamaService.generateResponse(
                PromptBuilder.buildRepositoryExplanationPrompt(owner, repo, fileContent)
            );

            List<String> techStack = extractTechStack(files);

            String setupInstructions = ollamaService.generateResponse(
                PromptBuilder.buildSetupInstructionsPrompt(owner, repo, fileContent)
            );

            long analysisTime = System.currentTimeMillis() - startTime;

            return RepoAnalyzeResponse.builder()
                .repositoryName(repo)
                .repositoryUrl("https://github.com/" + owner + "/" + repo)
                .description(description)
                .explanation(explanation)
                .techStack(techStack)
                .architecture(extractArchitecture(files))
                .setupInstructions(setupInstructions)
                .analysisTime(analysisTime)
                .build();

        } catch (Exception e) {
            throw new RuntimeException("Error analyzing repository: " + e.getMessage(), e);
        }
    }

    private String prepareFileContent(Map<String, String> files) {
        StringBuilder content = new StringBuilder();

        // Prioritize important files
        String[] priorityFiles = {"README.md", "pom.xml", "package.json", "build.gradle", "STRUCTURE.txt"};

        for (String priorityFile : priorityFiles) {
            if (files.containsKey(priorityFile)) {
                String fileContent = files.get(priorityFile);
                // Limit content length
                int maxLength = 2000;
                if (fileContent.length() > maxLength) {
                    fileContent = fileContent.substring(0, maxLength) + "\n... (truncated)";
                }
                content.append("=== ").append(priorityFile).append(" ===\n")
                       .append(fileContent).append("\n\n");
            }
        }

        // Add structure
        if (files.containsKey("STRUCTURE.txt")) {
            content.append("=== Directory Structure ===\n")
                   .append(files.get("STRUCTURE.txt")).append("\n");
        }

        // Add first few source files
        files.entrySet().stream()
            .filter(e -> e.getKey().startsWith("SOURCE:"))
            .limit(3)
            .forEach(e -> {
                String fileContent = e.getValue();
                if (fileContent.length() > 500) {
                    fileContent = fileContent.substring(0, 500) + "\n... (truncated)";
                }
                content.append("=== ").append(e.getKey().substring(7)).append(" ===\n")
                       .append(fileContent).append("\n\n");
            });

        return content.toString();
    }

    private List<String> extractTechStack(Map<String, String> files) {
        List<String> techStack = new ArrayList<>();

        // Check for specific files and extract technologies
        if (files.containsKey("pom.xml")) {
            techStack.add("Java");
            techStack.add("Maven");
            techStack.add("Spring Boot");
        }

        if (files.containsKey("package.json")) {
            techStack.add("JavaScript/TypeScript");
            techStack.add("Node.js");
            techStack.add("npm/yarn");

            // Check for common frameworks
            String packageJson = files.get("package.json");
            if (packageJson.contains("react")) {
                techStack.add("React");
            }
            if (packageJson.contains("vue")) {
                techStack.add("Vue");
            }
            if (packageJson.contains("angular")) {
                techStack.add("Angular");
            }
            if (packageJson.contains("express")) {
                techStack.add("Express.js");
            }
        }

        if (files.containsKey("build.gradle")) {
            techStack.add("Java");
            techStack.add("Gradle");
        }

        if (files.containsKey("requirements.txt")) {
            techStack.add("Python");
            techStack.add("pip");
        }

        if (files.containsKey("Dockerfile")) {
            techStack.add("Docker");
        }

        if (files.containsKey("go.mod")) {
            techStack.add("Go");
        }

        if (files.containsKey("Cargo.toml")) {
            techStack.add("Rust");
        }

        // Check README for more technologies
        if (files.containsKey("README.md")) {
            String readme = files.get("README.md").toLowerCase();
            String[] frameworks = {"postgresql", "mongodb", "redis", "elasticsearch", 
                                 "kubernetes", "docker", "aws", "gcp", "azure"};
            for (String framework : frameworks) {
                if (readme.contains(framework) && !techStack.contains(framework)) {
                    techStack.add(framework);
                }
            }
        }

        // Remove duplicates and return
        return techStack.stream().distinct().collect(Collectors.toList());
    }

    private Map<String, String> extractArchitecture(Map<String, String> files) {
        Map<String, String> architecture = new LinkedHashMap<>();

        if (files.containsKey("STRUCTURE.txt")) {
            architecture.put("Directory Structure", files.get("STRUCTURE.txt"));
        }

        if (files.containsKey("pom.xml")) {
            architecture.put("Build System", "Maven");
        }

        if (files.containsKey("package.json")) {
            architecture.put("Build System", "npm/yarn");
        }

        // Add patterns if detectable
        if (files.entrySet().stream().anyMatch(e -> e.getKey().contains("controller"))) {
            architecture.put("Pattern", "MVC / REST API");
        }

        if (files.entrySet().stream().anyMatch(e -> e.getKey().contains("service"))) {
            architecture.put("Layers", "Service-Oriented Architecture");
        }

        if (files.containsKey("Dockerfile")) {
            architecture.put("Deployment", "Containerized (Docker)");
        }

        return architecture;
    }

    public String chatAboutRepository(String owner, String repo, String userMessage) {
        try {
            // Fetch relevant files for context
            Map<String, String> files = gitHubService.fetchRepositoryFiles(owner, repo);
            String fileContent = prepareFileContent(files);

            // Generate chat response
            return ollamaService.generateResponse(
                PromptBuilder.buildChatPrompt(owner, repo, fileContent, userMessage)
            );

        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
}
