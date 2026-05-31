package com.explainer.controller;

import com.explainer.service.OllamaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/health")
@CrossOrigin(origins = "*")
public class HealthController {

    private final OllamaService ollamaService;

    public HealthController(OllamaService ollamaService) {
        this.ollamaService = ollamaService;
    }

    @GetMapping
    public ResponseEntity<Map<String, Object>> health() {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "ok");
        response.put("timestamp", System.currentTimeMillis());
        response.put("service", "GitHub Explainer Backend");
        response.put("version", "1.0.0");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/ollama")
    public ResponseEntity<Map<String, Object>> ollamaHealth() {
        Map<String, Object> response = new HashMap<>();
        
        boolean available = ollamaService.isOllamaAvailable();
        response.put("ollama_available", available);
        response.put("model", "llama3");
        
        if (available) {
            response.put("status", "ok");
            response.put("models", ollamaService.getAvailableModels());
        } else {
            response.put("status", "not_running");
            response.put("message", "Ollama is not running. Start Ollama with: ollama serve");
        }

        return ResponseEntity.ok(response);
    }
}
