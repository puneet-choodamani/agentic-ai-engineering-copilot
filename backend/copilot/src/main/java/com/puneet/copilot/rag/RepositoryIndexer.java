package com.puneet.copilot.rag;


import com.puneet.copilot.infrastrcuture.persistence.entity.CodeChunkEntity;
import com.puneet.copilot.infrastrcuture.persistence.repository.CodeChunkRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Set;

@Service

public class RepositoryIndexer {

    private static final String UPLOAD_DIR = "uploads";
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
    private final CodeChunkRepository chunkRepository;

    public RepositoryIndexer( CodeChunkRepository chunkRepository ) {
        this.chunkRepository = chunkRepository;
    }

    @Transactional
    public int indexRepository( String repositoryId ) {

        try {


            chunkRepository.deleteByRepositoryId(repositoryId);
            Path repositoryPath = Paths.get(UPLOAD_DIR, repositoryId);

            List<Path> files = Files.walk(repositoryPath).filter(Files::isRegularFile).toList();

            int chunkCount = 0;

            for (Path file : files) {
                String fileName = file.getFileName().toString();
                if (!isSupported(fileName)) {
                    continue;
                }

                String content = Files.readString(file);
                CodeChunkEntity chunk = new CodeChunkEntity();
                chunk.setRepositoryId(repositoryId);
                chunk.setFilePath(repositoryPath.relativize(file).toString());
                chunk.setFileType(getExtension(fileName));
                chunk.setContent(content);

                chunkRepository.save(chunk);

                chunkCount++;

            }

            return chunkCount;

        } catch (IOException e) {
            throw new RuntimeException("Failed to index repository", e);
        }

    }

    private boolean isSupported(
            String fileName ) {

        return SUPPORTED_EXTENSIONS
                .stream()
                .anyMatch(fileName::endsWith);
    }

    private String getExtension(
            String fileName ) {

        int index =
                fileName.lastIndexOf('.');

        if (index == -1) {
            return "";
        }

        return fileName.substring(index);
    }
}
