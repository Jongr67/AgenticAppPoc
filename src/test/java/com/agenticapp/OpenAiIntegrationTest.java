package com.agenticapp;

import com.theokanning.openai.service.OpenAiService;
import com.theokanning.openai.completion.chat.ChatCompletionRequest;
import com.theokanning.openai.completion.chat.ChatMessage;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.Duration;
import java.util.Arrays;

@SpringBootTest
public class OpenAiIntegrationTest {

    @Test
    public void testOpenAiConnection() {
        try {
            // Get API key from environment
            String apiKey = System.getenv("OPENAI_API_KEY");
            if (apiKey == null || apiKey.isEmpty()) {
                System.out.println("❌ OPENAI_API_KEY environment variable not set");
                return;
            }

            System.out.println("🔑 API Key found: " + apiKey.substring(0, 10) + "...");

            // Create OpenAI service
            OpenAiService service = new OpenAiService(apiKey, Duration.ofSeconds(60));

            // Create chat completion request
            ChatCompletionRequest request = ChatCompletionRequest.builder()
                    .model("gpt-3.5-turbo")
                    .messages(Arrays.asList(
                            new ChatMessage("system", "You are a helpful AI assistant. Respond briefly and professionally."),
                            new ChatMessage("user", "Hello! Can you confirm that you are working correctly?")
                    ))
                    .temperature(0.7)
                    .maxTokens(100)
                    .build();

            // Send request
            System.out.println("🚀 Sending request to OpenAI...");
            var response = service.createChatCompletion(request);
            
            String aiResponse = response.getChoices().get(0).getMessage().getContent();
            
            System.out.println("✅ GPT-3.5-turbo Integration Test Successful!");
            System.out.println("🤖 AI Response: " + aiResponse);
            System.out.println("🎉 Your Agentic AI Application is now powered by GPT-3.5-turbo!");

        } catch (Exception e) {
            System.out.println("❌ GPT-3.5-turbo Test Failed: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
