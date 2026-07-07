package com.puneet.copilot.config;


import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.googleai.GoogleAiGeminiChatModel;
import dev.langchain4j.model.ollama.OllamaChatModel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;

@Configuration
public class GeminiConfig {

    @Value("${app.gemini.api-key}")
    private  String apiKey;


    @Bean
    public ChatModel chatModel(){
        return GoogleAiGeminiChatModel.builder().
                apiKey(apiKey).modelName("gemini-2.5-flash-lite").
                build();
    }

//    @Bean
//    ChatModel chatModel() {
//
//        return OllamaChatModel.builder()
//                .baseUrl("http://localhost:11434")
//                .modelName("qwen3:8b")
//                .temperature(0.1)
//                .timeout(Duration.ofMinutes(5))
//                .logRequests(true)
//                .logResponses(true)
//                .build();
//
//    }
}
