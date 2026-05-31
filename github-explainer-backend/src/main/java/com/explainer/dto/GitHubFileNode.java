package com.explainer.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GitHubFileNode {
    private String name;
    private String path;
    private String type; // "file" or "dir"
    private String content;
    private String downloadUrl;
}
