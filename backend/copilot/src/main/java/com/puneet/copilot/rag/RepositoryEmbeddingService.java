package com.puneet.copilot.rag;


import com.puneet.copilot.infrastrcuture.persistence.entity.CodeChunkEntity;
import com.puneet.copilot.infrastrcuture.persistence.repository.CodeChunkRepository;
import com.puneet.copilot.infrastrcuture.persistence.repository.VectorRepository;
import com.puneet.copilot.service.EmbeddingService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RepositoryEmbeddingService {

    private static final int MAX_CONTENT_SIZE = 10000;

    private final CodeChunkRepository chunkRepositiry;

    private final EmbeddingService embeddingService;

    private final VectorRepository vectorRepository;

    public RepositoryEmbeddingService( CodeChunkRepository chunkRepositiry, EmbeddingService embeddingService, VectorRepository vectorRepository ) {
        this.chunkRepositiry = chunkRepositiry;
        this.embeddingService = embeddingService;
        this.vectorRepository = vectorRepository;
    }


    public int embedRepository( String repositoryId ) {
        List<CodeChunkEntity> chunks = chunkRepositiry.findByRepositoryId(repositoryId);
        int count = 0;
        for (CodeChunkEntity chunk : chunks) {
            String content = chunk.getContent();
            if (content == null || content.isBlank()) {
                continue;
            }
            if (content.length() > MAX_CONTENT_SIZE) {
                content = content.substring(0, MAX_CONTENT_SIZE);
            }
            float[] embedding = embeddingService.generateEmbedding(content);
            vectorRepository.updateEmbedding(chunk.getId(), embedding);
            count++;
        }
        return count;
    }

}
