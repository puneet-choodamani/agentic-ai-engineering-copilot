package com.puneet.copilot.ingestion;

import com.puneet.copilot.config.EmbeddingConfig;
import com.puneet.copilot.config.EmbeddingProperties;
import com.puneet.copilot.infrastrcuture.persistence.entity.RepositoryEntity;
import com.puneet.copilot.infrastrcuture.persistence.entity.RepositoryStatus;
import com.puneet.copilot.infrastrcuture.persistence.repository.RepositoryJpaRepository;
import com.puneet.copilot.intelligence.model.ParsedFile;
import com.puneet.copilot.intelligence.registry.LanguageParserRegistry;
import com.puneet.copilot.knowledge.service.RepositoryKnowledgeService;
import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.document.DocumentSplitter;
import dev.langchain4j.data.document.Metadata;
import dev.langchain4j.data.document.splitter.DocumentSplitters;
import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.store.embedding.EmbeddingSearchResult;
import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.store.embedding.filter.Filter;
import dev.langchain4j.store.embedding.filter.MetadataFilterBuilder;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

@Service
@Slf4j
public class RepositoryIngestionService {

    private static final Set<String> SUPPORTED_EXTENSIONS =
            Set.of(
                    ".java",
                    ".xml",
                    ".yml",
                    ".yaml",
                    ".properties",
                    ".ts",
                    ".tsx",
                    ".js",
                    ".jsx",
                    ".json",
                    ".md",
                    ".sql"
            );
    private final EmbeddingStore<TextSegment> embeddingStore;
    private final EmbeddingModel embeddingModel;
    private final RepositoryJpaRepository repositoryRepository;
    private final LanguageParserRegistry parserRegistry;
    private final RepositoryKnowledgeService repositoryKnowledgeService;
    private final EmbeddingProperties embeddingProperties;

    public RepositoryIngestionService( EmbeddingStore<TextSegment> embeddingStore,
                                       EmbeddingModel embeddingModel, RepositoryJpaRepository repositoryRepository,
                                       LanguageParserRegistry parserRegistry,
                                       RepositoryKnowledgeService repositoryKnowledgeService,
                                       EmbeddingProperties embeddingProperties ) {
        this.embeddingStore = embeddingStore;
        this.embeddingModel = embeddingModel;
        this.repositoryRepository = repositoryRepository;
        this.parserRegistry = parserRegistry;
        this.repositoryKnowledgeService = repositoryKnowledgeService;
        this.embeddingProperties= embeddingProperties;
    }

    @Transactional
    public int ingestFile( String repositoryId, String filePath, String content ) {

        Metadata metadata = new Metadata();
        metadata.put("repositoryId", repositoryId);
        metadata.put("filePath", filePath);

        String documentContent = """
                File: %s

                %s
                """.formatted(
                filePath,
                content);

        Document document = Document.from(documentContent, metadata);
        DocumentSplitter splitter = DocumentSplitters.recursive(800, 100);
        List<TextSegment> segments =
                splitter.split(document);

        for (TextSegment segment : segments) {

            Embedding embedding =
                    embeddingModel
                            .embed(segment.text())
                            .content();

            embeddingStore.add(embedding, segment);
        }

       return segments.size();

    }

    @Transactional
    public int ingestRepository( String repositoryId ) throws IOException {
        RepositoryEntity repository = repositoryRepository.findById(repositoryId).orElseThrow();
        try {

            Filter repositoryFilter = MetadataFilterBuilder.metadataKey("repositoryId").isEqualTo(repositoryId);

            embeddingStore.removeAll(repositoryFilter);
            repositoryKnowledgeService.delete(repositoryId);

            repository.setStatus(RepositoryStatus.INDEXING);
            repositoryRepository.save(repository);
            Path repositoryPath = Paths.get("uploads", repositoryId);
            int segmentCount = 0;
            List<Path> files =
                    Files.walk(repositoryPath)
                            .filter(Files::isRegularFile).filter(path -> isSupported(path.getFileName().toString()))
                            .toList();
            for (Path file : files) {
                if (shouldGenerateEmbedding(file)) {
                    segmentCount += ingestFile(
                            repositoryId,
                            repositoryPath.relativize(file).toString(),
                            Files.readString(file));
                } else {
                    log.debug("Skipping embedding for {}", file);
                }

                parserRegistry.resolve(file)
                        .ifPresentOrElse(parser -> {

                            log.info("Parser found: {}", parser.getClass().getSimpleName());

                            try {

                                ParsedFile parsedFile = parser.parse(file);

                                log.info("Parsed language={}, classes={}",
                                        parsedFile.language(),
                                        parsedFile.classes().size());

                                repositoryKnowledgeService.process(repositoryId, parsedFile);

                                log.info("Knowledge saved");

                            } catch (Exception e) {
                                log.error("Parser failed", e);
                            }

                        }, () -> {
                            log.info("No parser for {}", file);
                        });
            }

            repository.setSegmentCount(segmentCount);
            repository.setStatus(RepositoryStatus.INDEXED);
            repository.setIndexedAt(LocalDateTime.now());

            repositoryRepository.save(repository);

            return segmentCount;
        } catch (Exception e) {
            repository.setStatus(
                    RepositoryStatus.FAILED);

            repositoryRepository.save(
                    repository);

            throw e;
        }

    }

    private boolean isSupported(
            String fileName ) {

        return SUPPORTED_EXTENSIONS
                .stream()
                .anyMatch(
                        fileName::endsWith);
    }

    private boolean shouldGenerateEmbedding(Path file) {

        String fileName = file.getFileName().toString();

        int index = fileName.lastIndexOf('.');

        if (index == -1) {
            return false;
        }

        String extension = fileName.substring(index + 1);

        return embeddingProperties
                .getEnabledExtensions()
                .contains(extension);
    }
}
