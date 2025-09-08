package com.agenticapp.service;

import com.theokanning.openai.completion.chat.ChatCompletionRequest;
import com.theokanning.openai.completion.chat.ChatCompletionResult;
import com.theokanning.openai.completion.chat.ChatMessage;
import com.theokanning.openai.service.OpenAiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class OpenAiServiceHelper {

    @Autowired
    private OpenAiService openAiService;

    @Autowired
    private com.agenticapp.config.OpenAiConfig openAiConfig;

    /**
     * Send a chat completion request to OpenAI
     */
    public String sendChatCompletion(String systemMessage, String userMessage) {
        try {
            ChatCompletionRequest request = ChatCompletionRequest.builder()
                    .model(openAiConfig.getModel())
                    .messages(Arrays.asList(
                            new ChatMessage("system", systemMessage),
                            new ChatMessage("user", userMessage)
                    ))
                    .temperature(openAiConfig.getTemperature())
                    .maxTokens(openAiConfig.getMaxTokens())
                    .build();

            ChatCompletionResult response = openAiService.createChatCompletion(request);
            return response.getChoices().get(0).getMessage().getContent();

        } catch (Exception e) {
            throw new RuntimeException("Failed to get response from OpenAI: " + e.getMessage(), e);
        }
    }

    /**
     * Send a chat completion request with multiple messages
     */
    public String sendChatCompletion(List<ChatMessage> messages) {
        try {
            ChatCompletionRequest request = ChatCompletionRequest.builder()
                    .model(openAiConfig.getModel())
                    .messages(messages)
                    .temperature(openAiConfig.getTemperature())
                    .maxTokens(openAiConfig.getMaxTokens())
                    .build();

            ChatCompletionResult response = openAiService.createChatCompletion(request);
            return response.getChoices().get(0).getMessage().getContent();

        } catch (Exception e) {
            throw new RuntimeException("Failed to get response from OpenAI: " + e.getMessage(), e);
        }
    }

    /**
     * Send a chat completion request with custom parameters
     */
    public String sendChatCompletion(String systemMessage, String userMessage, 
                                   Double temperature, Integer maxTokens) {
        try {
            ChatCompletionRequest request = ChatCompletionRequest.builder()
                    .model(openAiConfig.getModel())
                    .messages(Arrays.asList(
                            new ChatMessage("system", systemMessage),
                            new ChatMessage("user", userMessage)
                    ))
                    .temperature(temperature != null ? temperature : openAiConfig.getTemperature())
                    .maxTokens(maxTokens != null ? maxTokens : openAiConfig.getMaxTokens())
                    .build();

            ChatCompletionResult response = openAiService.createChatCompletion(request);
            return response.getChoices().get(0).getMessage().getContent();

        } catch (Exception e) {
            throw new RuntimeException("Failed to get response from OpenAI: " + e.getMessage(), e);
        }
    }
}
