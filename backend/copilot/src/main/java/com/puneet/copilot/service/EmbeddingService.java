package com.puneet.copilot.service;


import dev.langchain4j.model.embedding.EmbeddingModel;
import org.springframework.stereotype.Service;

@Service
public class EmbeddingService {

    private final EmbeddingModel embeddingModel;

    public EmbeddingService( EmbeddingModel embeddingModel ) {
        this.embeddingModel = embeddingModel;
    }

    public float[] generateEmbedding(String text){
        return embeddingModel.embed(text).content().vector();
    }
}
