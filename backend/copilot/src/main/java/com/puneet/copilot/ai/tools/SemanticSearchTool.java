package com.puneet.copilot.ai.tools;

import com.puneet.copilot.ai.context.ConversationContextHolder;
import dev.langchain4j.agent.tool.Tool;
import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.store.embedding.EmbeddingSearchRequest;
import dev.langchain4j.store.embedding.EmbeddingSearchResult;
import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.store.embedding.filter.Filter;
import dev.langchain4j.store.embedding.filter.MetadataFilterBuilder;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
@Slf4j
public class SemanticSearchTool {

    private final EmbeddingStore<TextSegment> embeddingstore;

    private final EmbeddingModel embeddingModel;

    public SemanticSearchTool( EmbeddingStore<TextSegment> embeddingstore, EmbeddingModel embeddingModel ) {
        this.embeddingstore = embeddingstore;
        this.embeddingModel = embeddingModel;
    }

    @Tool("""
            Search the repository semantically.
            Use this when answering conceptual questions
            architecture questions or loading code
            """)
    public String search( String query ) {
        String repositoryId =
                ConversationContextHolder
                        .get()
                        .repositoryId();
         log.info("Semantic search tool called");
        Embedding embedding = embeddingModel.embed(query).content();

        Filter filter = MetadataFilterBuilder.metadataKey("repositoryId").isEqualTo(repositoryId);

        EmbeddingSearchRequest request = EmbeddingSearchRequest.builder().
                queryEmbedding(embedding).
                filter(filter).maxResults(5).minScore(0.5).build();

        EmbeddingSearchResult<TextSegment> result= embeddingstore.search(request);

        return result.matches().stream().map(match-> match.embedded().text()).collect(Collectors.joining("\n\n"));

    }
}
