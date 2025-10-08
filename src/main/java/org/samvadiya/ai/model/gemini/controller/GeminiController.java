package org.samvadiya.ai.model.gemini.controller;

import java.util.Map;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class GeminiController {
private final ChatClient chatClient;
    // The ChatClient is configured automatically by Spring Boot
    // using the properties you defined earlier.
    @Autowired
    public GeminiController(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    @GetMapping("/ai/ask")
    public Map<String, String> askGemini(@RequestParam(defaultValue = "Tell me a joke about a robot.") String question) {
        // Use the chatClient to send the prompt to the Gemini API
        String answer = chatClient.prompt()
                              .user(question)
                              .call()
                              .content();

    return Map.of("question", question, "answer", answer);
    }

    @GetMapping("/health")
    public String healthCheck() {
        return "GeminiController is up and running!";
    }   
}
