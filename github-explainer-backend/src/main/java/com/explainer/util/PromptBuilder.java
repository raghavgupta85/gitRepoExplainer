package com.explainer.util;

public class PromptBuilder {

    public static String buildRepositoryExplanationPrompt(String owner, String repo, String fileContent) {
        return String.format("""
                Analyze this GitHub repository and provide a comprehensive explanation.
                
                Repository: %s/%s
                
                Repository Contents Summary:
                %s
                
                Please provide:
                1. A clear explanation of what this repository does
                2. The main purpose and goals
                3. Key features
                4. Who should use this project
                
                Be concise but informative.""", owner, repo, fileContent);
    }

    public static String buildArchitectureAnalysisPrompt(String owner, String repo, String fileContent) {
        return String.format("""
                Analyze the architecture of this GitHub repository.
                
                Repository: %s/%s
                
                Repository Structure:
                %s
                
                Please analyze and provide:
                1. Overall architecture pattern (MVC, Microservices, Monolithic, etc.)
                2. Main components and their responsibilities
                3. How different parts communicate
                4. Technology layers
                5. Recommended improvements
                
                Be technical but accessible.""", owner, repo, fileContent);
    }

    public static String buildTechStackPrompt(String owner, String repo, String fileContent) {
        return String.format("""
                Identify and explain the technology stack of this repository.
                
                Repository: %s/%s
                
                Configuration Files and Content:
                %s
                
                Please identify:
                1. Programming languages used
                2. Frameworks and libraries
                3. Build tools and build system
                4. Testing frameworks
                5. Database/Data storage solutions
                6. DevOps and deployment tools
                7. Other key technologies
                
                For each technology, briefly explain its role in the project.""", owner, repo, fileContent);
    }

    public static String buildSetupInstructionsPrompt(String owner, String repo, String fileContent) {
        return String.format("""
                Based on this repository's configuration, provide setup instructions.
                
                Repository: %s/%s
                
                Configuration and Documentation:
                %s
                
                Please provide:
                1. Prerequisites (tools, versions required)
                2. Installation steps
                3. Configuration steps
                4. How to run the project
                5. Common issues and solutions
                
                Format the response clearly with numbered steps.""", owner, repo, fileContent);
    }

    public static String buildChatPrompt(String owner, String repo, String repositoryContext, String userMessage) {
        return String.format("""
                You are an AI assistant helping developers understand a GitHub repository.
                
                Repository: %s/%s
                
                Repository Context:
                %s
                
                User Question: %s
                
                Please answer the user's question based on the repository context provided.
                Be helpful, accurate, and technical. If you don't know the answer based on the context,
                say so and suggest what information would be helpful.""", owner, repo, repositoryContext, userMessage);
    }

    public static String buildQuickAnalysisPrompt(String owner, String repo, String fileContent) {
        return String.format("""
                Provide a quick analysis of this GitHub repository.
                
                Repository: %s/%s
                
                Repository Summary:
                %s
                
                Please provide in a few sentences:
                1. What this repo does
                2. Main technologies used
                3. Key features or components
                
                Be concise.""", owner, repo, fileContent);
    }
}
