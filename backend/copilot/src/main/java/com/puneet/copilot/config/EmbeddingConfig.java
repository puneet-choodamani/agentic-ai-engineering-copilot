package com.puneet.copilot.config;


import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.googleai.GoogleAiEmbeddingModel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class EmbeddingConfig {


    @Value("${app.gemini.api-key}")
    private String apiKey;


    @Bean
    public EmbeddingModel embeddingModel(){

        return GoogleAiEmbeddingModel.builder().modelName("gemini-embedding-001").apiKey(apiKey).build();
    }
}
