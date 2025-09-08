package com.agenticapp.controller;

import com.agenticapp.service.OpenAiServiceHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/test")
@CrossOrigin(origins = "*")
public class TestController {
    
    @Autowired
    private OpenAiServiceHelper openAiService;
    
    /**
     * Test OpenAI integration
     */
    @GetMapping("/openai")
    public ResponseEntity<String> testOpenAI() {
        try {
            String systemMessage = "You are a helpful AI assistant. Respond briefly and professionally.";
            String userMessage = "Hello! Can you confirm that you are working correctly?";
            
            String response = openAiService.sendChatCompletion(systemMessage, userMessage);
            
            return ResponseEntity.ok("OpenAI Test Successful!\n\nResponse: " + response);
            
        } catch (Exception e) {
            return ResponseEntity.status(500)
                    .body("OpenAI Test Failed: " + e.getMessage());
        }
    }
    
    /**
     * Test OpenAI with custom message
     */
    @PostMapping("/openai")
    public ResponseEntity<String> testOpenAIWithMessage(@RequestBody String message) {
        try {
            String systemMessage = "You are a helpful AI assistant. Respond briefly and professionally.";
            
            String response = openAiService.sendChatCompletion(systemMessage, message);
            
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            return ResponseEntity.status(500)
                    .body("OpenAI Test Failed: " + e.getMessage());
        }
    }
}
