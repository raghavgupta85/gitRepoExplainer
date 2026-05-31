package com.explainer.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.HttpClientErrorException;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class GitHubService {

    private static final String GITHUB_API_BASE = "https://api.github.com";
    private static final String[] CONFIG_FILES = {
        "README.md", "pom.xml", "package.json", "build.gradle", "Dockerfile",
        "requirements.txt", "Gemfile", "go.mod", "Cargo.toml", "gradle.properties"
    };
    private static final Set<String> BINARY_EXTENSIONS = Set.of(
        ".jar", ".class", ".o", ".so", ".dll", ".exe", ".pyc", ".pyo"
    );
    private static final Set<String> IGNORE_DIRS = Set.of(
        "node_modules", "build", "dist", "target", ".git", ".github", "__pycache__",
        ".pytest_cache", "venv", "env", "vendor", ".cargo"
    );

    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper;

    public GitHubService() {
        this.restTemplate = new RestTemplate();
        this.objectMapper = new ObjectMapper();
    }

    public Map<String, String> fetchRepositoryFiles(String owner, String repo) {
        Map<String, String> files = new LinkedHashMap<>();

        try {
            // Fetch README first
            Optional<String> readme = fetchFileContent(owner, repo, "README.md");
            if (readme.isPresent()) {
                files.put("README.md", readme.get());
            }

            // Fetch config files
            for (String configFile : CONFIG_FILES) {
                try {
                    Optional<String> content = fetchFileContent(owner, repo, configFile);
                    if (content.isPresent()) {
                        files.put(configFile, content.get());
                    }
                } catch (Exception e) {
                    // Continue if file doesn't exist
                }
            }

            // Fetch repository structure
            String structure = fetchRepositoryStructure(owner, repo);
            if (!structure.isEmpty()) {
                files.put("STRUCTURE.txt", structure);
            }

            // Fetch top-level source files (first 20)
            fetchSourceFiles(owner, repo, "").forEach((name, content) -> {
                if (files.size() < 30) { // Limit total files
                    files.put("SOURCE:" + name, content);
                }
            });

        } catch (Exception e) {
            System.err.println("Error fetching repository files: " + e.getMessage());
        }

        return files;
    }

    private Optional<String> fetchFileContent(String owner, String repo, String filePath) {
        try {
            String url = String.format("%s/repos/%s/%s/contents/%s", 
                GITHUB_API_BASE, owner, repo, filePath);
            
            String response = restTemplate.getForObject(url, String.class);
            JsonNode root = objectMapper.readTree(response);
            
            if (root.has("content") && !root.get("content").isNull()) {
                String encodedContent = root.get("content").asText();
                // GitHub API returns base64 encoded content
                return Optional.of(new String(Base64.getDecoder().decode(encodedContent)));
            }
        } catch (HttpClientErrorException.NotFound e) {
            // File not found, return empty
        } catch (Exception e) {
            System.err.println("Error fetching file " + filePath + ": " + e.getMessage());
        }
        return Optional.empty();
    }

    private String fetchRepositoryStructure(String owner, String repo) {
        try {
            String url = String.format("%s/repos/%s/%s/contents", 
                GITHUB_API_BASE, owner, repo);
            
            String response = restTemplate.getForObject(url, String.class);
            JsonNode root = objectMapper.readTree(response);
            
            StringBuilder structure = new StringBuilder();
            structure.append(String.format("Repository: %s/%s\n", owner, repo));
            structure.append("Structure:\n");
            
            if (root.isArray()) {
                root.forEach(item -> {
                    String name = item.get("name").asText();
                    String type = item.get("type").asText();
                    structure.append(String.format("%s %s\n", type.equals("dir") ? "[DIR]" : "[FILE]", name));
                });
            }
            
            return structure.toString();
        } catch (Exception e) {
            System.err.println("Error fetching repository structure: " + e.getMessage());
            return "";
        }
    }

    private Map<String, String> fetchSourceFiles(String owner, String repo, String path) {
        Map<String, String> sourceFiles = new LinkedHashMap<>();

        try {
            String url = String.format("%s/repos/%s/%s/contents%s", 
                GITHUB_API_BASE, owner, repo, path.isEmpty() ? "" : "/" + path);
            
            String response = restTemplate.getForObject(url, String.class);
            JsonNode root = objectMapper.readTree(response);
            
            if (root.isArray()) {
                root.forEach(item -> {
                    String name = item.get("name").asText();
                    String type = item.get("type").asText();
                    
                    if (type.equals("file") && shouldIncludeFile(name)) {
                        String filePath = path.isEmpty() ? name : path + "/" + name;
                        try {
                            Optional<String> content = fetchFileContent(owner, repo, filePath);
                            content.ifPresent(c -> sourceFiles.put(filePath, c));
                        } catch (Exception e) {
                            // Continue on error
                        }
                    }
                });
            }
        } catch (Exception e) {
            System.err.println("Error fetching source files: " + e.getMessage());
        }

        return sourceFiles;
    }

    private boolean shouldIncludeFile(String fileName) {
        // Check if it's a binary file
        for (String ext : BINARY_EXTENSIONS) {
            if (fileName.endsWith(ext)) {
                return false;
            }
        }

        // Check if it's a common source file
        String[] sourceExtensions = {
            ".java", ".js", ".ts", ".tsx", ".jsx", ".py", ".go", ".rs", ".cpp", ".c",
            ".h", ".scala", ".kotlin", ".rb", ".php", ".swift", ".m", ".yaml", ".yml",
            ".json", ".xml", ".html", ".css", ".sql", ".sh", ".bash", ".gradle"
        };

        for (String ext : sourceExtensions) {
            if (fileName.endsWith(ext)) {
                return true;
            }
        }

        // Include some special files
        return fileName.equals("Dockerfile") || fileName.equals("Makefile") || 
               fileName.equals(".gitignore") || fileName.equals("LICENSE");
    }

    public String getRepositoryDescription(String owner, String repo) {
        try {
            String url = String.format("%s/repos/%s/%s", GITHUB_API_BASE, owner, repo);
            String response = restTemplate.getForObject(url, String.class);
            JsonNode root = objectMapper.readTree(response);
            
            return root.get("description").isNull() ? 
                "No description available" : 
                root.get("description").asText();
        } catch (Exception e) {
            return "Unable to fetch description";
        }
    }

    public boolean repositoryExists(String owner, String repo) {
        try {
            String url = String.format("%s/repos/%s/%s", GITHUB_API_BASE, owner, repo);
            restTemplate.getForObject(url, String.class);
            return true;
        } catch (HttpClientErrorException.NotFound e) {
            return false;
        } catch (Exception e) {
            return false;
        }
    }
}
