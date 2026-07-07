package com.puneet.copilot.retrieval;

import dev.langchain4j.store.embedding.pgvector.PgVectorEmbeddingStore;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class EmbeddingStoreConfig {

    @Bean
    public PgVectorEmbeddingStore embeddingStore() {

        return PgVectorEmbeddingStore
                .builder()
                .host("localhost")
                .port(5432)
                .database("copilot")
                .user("postgres")
                .password("postgres")
                .table("langchain_embeddings")
                .dimension(3072)
                .createTable(true)
                .build();
    }
}
