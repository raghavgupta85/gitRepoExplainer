package com.explainer.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RepoAnalyzeResponse {
    private String repositoryName;
    private String repositoryUrl;
    private String description;
    private String explanation;
    private List<String> techStack;
    private Map<String, String> architecture;
    private String setupInstructions;
    private long analysisTime;
}
