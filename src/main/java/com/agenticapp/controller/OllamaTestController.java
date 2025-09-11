package com.agenticapp.controller;

import com.agenticapp.service.AiServiceRouter;
import com.agenticapp.service.OllamaServiceHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/ollama")
@CrossOrigin(origins = "*")
public class OllamaTestController {
    
    @Autowired
    private OllamaServiceHelper ollamaServiceHelper;
    
    @Autowired
    private AiServiceRouter aiServiceRouter;
    
    @GetMapping("/health")
    public ResponseEntity<Map<String, Object>> health() {
        Map<String, Object> response = new HashMap<>();
        
        boolean ollamaAvailable = ollamaServiceHelper.isOllamaAvailable();
        String activeService = aiServiceRouter.getActiveService();
        
        response.put("ollamaAvailable", ollamaAvailable);
        response.put("activeService", activeService);
        response.put("status", ollamaAvailable ? "Ollama is running" : "Ollama is not available");
        
        return ResponseEntity.ok(response);
    }
    
    @PostMapping("/test")
    public ResponseEntity<Map<String, Object>> testOllama(@RequestBody Map<String, String> request) {
        Map<String, Object> response = new HashMap<>();
        
        String message = request.getOrDefault("message", "Hello, how are you?");
        
        try {
            String aiResponse = aiServiceRouter.sendChatCompletion(message);
            String activeService = aiServiceRouter.getActiveService();
            
            response.put("success", true);
            response.put("message", message);
            response.put("response", aiResponse);
            response.put("service", activeService);
            
        } catch (Exception e) {
            response.put("success", false);
            response.put("error", e.getMessage());
            response.put("service", aiServiceRouter.getActiveService());
        }
        
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/status")
    public ResponseEntity<Map<String, Object>> status() {
        Map<String, Object> response = new HashMap<>();
        
        response.put("ollamaAvailable", ollamaServiceHelper.isOllamaAvailable());
        response.put("activeService", aiServiceRouter.getActiveService());
        response.put("message", "Check /api/v1/ollama/health for detailed status");
        
        return ResponseEntity.ok(response);
    }
}

