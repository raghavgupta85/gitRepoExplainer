package com.explainer.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
public class OllamaService {

    @Value("${ollama.api.url:http://localhost:11434}")
    private String ollamaApiUrl;

    @Value("${ollama.model.name:llama3}")
    private String modelName;

    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper;
    private static final long TIMEOUT_MS = 180000; // 3 minutes

    public OllamaService() {
        this.restTemplate = new RestTemplate();
        this.objectMapper = new ObjectMapper();
    }

    public String generateResponse(String prompt) {
        try {
            long startTime = System.currentTimeMillis();
            String url = String.format("%s/api/generate", ollamaApiUrl);

            Map<String, Object> requestBody = new HashMap<>();
            requestBody.put("model", modelName);
            requestBody.put("prompt", prompt);
            requestBody.put("stream", false);

            String response = restTemplate.postForObject(url, requestBody, String.class);

            long elapsedTime = System.currentTimeMillis() - startTime;
            if (elapsedTime > TIMEOUT_MS) {
                throw new RuntimeException("Ollama request timeout: " + elapsedTime + "ms");
            }

            if (response != null) {
                JsonNode root = objectMapper.readTree(response);
                return root.get("response").asText();
            }

            return "Unable to generate response";

        } catch (Exception e) {
            System.err.println("Error generating response from Ollama: " + e.getMessage());
            return "Error: " + e.getMessage();
        }
    }

    public boolean isOllamaAvailable() {
        try {
            String url = String.format("%s/api/tags", ollamaApiUrl);
            String response = restTemplate.getForObject(url, String.class);
            return response != null && !response.isEmpty();
        } catch (Exception e) {
            System.err.println("Ollama not available: " + e.getMessage());
            return false;
        }
    }

    public String getAvailableModels() {
        try {
            String url = String.format("%s/api/tags", ollamaApiUrl);
            String response = restTemplate.getForObject(url, String.class);
            
            if (response != null) {
                JsonNode root = objectMapper.readTree(response);
                StringBuilder models = new StringBuilder();
                
                if (root.has("models") && root.get("models").isArray()) {
                    root.get("models").forEach(model -> {
                        models.append(model.get("name").asText()).append(", ");
                    });
                    return models.toString();
                }
            }

            return "No models available";

        } catch (Exception e) {
            System.err.println("Error fetching available models: " + e.getMessage());
            return "Unable to fetch models";
        }
    }
}
