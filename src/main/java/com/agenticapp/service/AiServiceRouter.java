package com.agenticapp.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class AiServiceRouter {
    
    private static final Logger logger = LoggerFactory.getLogger(AiServiceRouter.class);
    
    @Autowired
    private OpenAiServiceHelper openAiServiceHelper;
    
    @Autowired
    private OllamaServiceHelper ollamaServiceHelper;
    
    @Value("${ai.ollama.enabled:true}")
    private boolean ollamaEnabled;
    
    @Value("${ai.openai.api-key:your-openai-api-key-here}")
    private String openaiApiKey;
    
    public String sendChatCompletion(String systemMessage, String userMessage) {
        // Try Ollama first if enabled and available
        if (ollamaEnabled && ollamaServiceHelper.isOllamaAvailable()) {
            logger.info("Using Ollama for AI completion");
            return ollamaServiceHelper.sendChatCompletion(systemMessage, userMessage);
        }
        
        // Fall back to OpenAI if API key is configured
        if (openaiApiKey != null && !openaiApiKey.equals("your-openai-api-key-here")) {
            logger.info("Using OpenAI for AI completion");
            try {
                return openAiServiceHelper.sendChatCompletion(systemMessage, userMessage);
            } catch (Exception e) {
                logger.warn("OpenAI failed, trying Ollama: {}", e.getMessage());
                if (ollamaServiceHelper.isOllamaAvailable()) {
                    return ollamaServiceHelper.sendChatCompletion(systemMessage, userMessage);
                }
                throw e;
            }
        }
        
        // If neither is available, return a helpful message
        logger.error("No AI service available - Ollama not running and OpenAI not configured");
        return "Error: No AI service available. Please either:\n" +
               "1. Install and start Ollama (free): https://ollama.ai/\n" +
               "2. Set up OpenAI API key with credits\n" +
               "3. Check the setup-ollama.md file for instructions";
    }
    
    public String sendChatCompletion(String userMessage) {
        return sendChatCompletion("You are a helpful AI assistant.", userMessage);
    }
    
    public String getActiveService() {
        if (ollamaEnabled && ollamaServiceHelper.isOllamaAvailable()) {
            return "Ollama (Free)";
        } else if (openaiApiKey != null && !openaiApiKey.equals("your-openai-api-key-here")) {
            return "OpenAI (Paid)";
        } else {
            return "None Available";
        }
    }
}

