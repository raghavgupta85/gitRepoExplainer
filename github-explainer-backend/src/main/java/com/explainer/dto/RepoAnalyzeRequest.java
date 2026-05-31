package com.explainer.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RepoAnalyzeRequest {
    private String repositoryUrl;
    private String owner;
    private String repo;
}
