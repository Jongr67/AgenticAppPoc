package com.agenticapp.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
public class OllamaServiceHelper {
    
    private static final Logger logger = LoggerFactory.getLogger(OllamaServiceHelper.class);
    
    @Value("${ai.ollama.base-url:http://localhost:11434}")
    private String baseUrl;
    
    @Value("${ai.ollama.model:llama2}")
    private String model;
    
    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper;
    
    public OllamaServiceHelper() {
        this.restTemplate = new RestTemplate();
        this.objectMapper = new ObjectMapper();
    }
    
    public String sendChatCompletion(String systemMessage, String userMessage) {
        try {
            logger.info("Sending request to Ollama with model: {}", model);
            
            Map<String, Object> request = new HashMap<>();
            request.put("model", model);
            request.put("prompt", systemMessage + "\n\nUser: " + userMessage);
            request.put("stream", false);
            
            String url = baseUrl + "/api/generate";
            
            Map<String, Object> response = restTemplate.postForObject(url, request, Map.class);
            
            if (response != null && response.containsKey("response")) {
                String aiResponse = (String) response.get("response");
                logger.info("Received response from Ollama: {}", aiResponse.substring(0, Math.min(100, aiResponse.length())));
                return aiResponse;
            } else {
                logger.error("Unexpected response format from Ollama: {}", response);
                return "Error: Unexpected response format from Ollama";
            }
            
        } catch (Exception e) {
            logger.error("Error calling Ollama API: {}", e.getMessage(), e);
            return "Error: Failed to get response from Ollama - " + e.getMessage();
        }
    }
    
    public String sendChatCompletion(String userMessage) {
        return sendChatCompletion("You are a helpful AI assistant.", userMessage);
    }
    
    public boolean isOllamaAvailable() {
        try {
            String url = baseUrl + "/api/tags";
            restTemplate.getForObject(url, Map.class);
            return true;
        } catch (Exception e) {
            logger.warn("Ollama is not available: {}", e.getMessage());
            return false;
        }
    }
}

