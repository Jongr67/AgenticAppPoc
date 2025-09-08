package com.agenticapp.controller;

import com.agenticapp.service.OpenAiServiceHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/simple")
@CrossOrigin(origins = "*")
public class SimpleTestController {
    
    @Autowired
    private OpenAiServiceHelper openAiService;
    
    /**
     * Simple GPT-4 test without database operations
     */
    @GetMapping("/test-gpt4")
    public ResponseEntity<String> testGPT4() {
        try {
            String systemMessage = "You are a helpful AI assistant. Respond briefly and professionally.";
            String userMessage = "Hello! Can you confirm that you are working correctly?";
            
            String response = openAiService.sendChatCompletion(systemMessage, userMessage);
            
            return ResponseEntity.ok("✅ GPT-4 Integration Test Successful!\n\n" +
                    "🤖 AI Response: " + response + "\n\n" +
                    "🎉 Your Agentic AI Application is now powered by GPT-4!");
            
        } catch (Exception e) {
            return ResponseEntity.status(500)
                    .body("❌ GPT-4 Test Failed: " + e.getMessage() + "\n\n" +
                            "Please check your OpenAI API key and try again.");
        }
    }
    
    /**
     * Test GPT-4 with custom message
     */
    @PostMapping("/test-gpt4")
    public ResponseEntity<String> testGPT4WithMessage(@RequestBody String message) {
        try {
            String systemMessage = "You are a helpful AI assistant. Respond briefly and professionally.";
            
            String response = openAiService.sendChatCompletion(systemMessage, message);
            
            return ResponseEntity.ok("🤖 GPT-4 Response:\n\n" + response);
            
        } catch (Exception e) {
            return ResponseEntity.status(500)
                    .body("❌ GPT-4 Test Failed: " + e.getMessage());
        }
    }
}
