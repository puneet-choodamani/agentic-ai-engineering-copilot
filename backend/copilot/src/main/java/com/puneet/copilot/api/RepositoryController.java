package com.puneet.copilot.api;


import com.puneet.copilot.infrastrcuture.persistence.entity.RepositoryEntity;
import com.puneet.copilot.ingestion.RepositoryIngestionService;
import com.puneet.copilot.knowledge.service.RepositoryKnowledgeService;
import com.puneet.copilot.rag.RepositoryEmbeddingService;
import com.puneet.copilot.service.FileStorageService;
import com.puneet.copilot.service.RepositoryService;
import com.puneet.copilot.shared.dto.*;
import com.puneet.copilot.shared.utils.ZipExtractor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/repositories")
@CrossOrigin(origins = "http://localhost:5173")
public class RepositoryController {

    private final RepositoryService repositoryService;
    private final FileStorageService fileStorageService;
    private final RepositoryEmbeddingService embeddingService;
    private final RepositoryIngestionService repositoryIngestionService;

    private final RepositoryKnowledgeService repositoryKnowledgeService;

    public RepositoryController( RepositoryService repositoryService,
                                 FileStorageService fileStorageService,
                                 RepositoryEmbeddingService embeddingService ,
                                 RepositoryIngestionService repositoryIngestionService,
                                 RepositoryKnowledgeService repositoryKnowledgeService
    ) {

        this.repositoryService= repositoryService;
        this.fileStorageService = fileStorageService;
        this.embeddingService = embeddingService;
        this.repositoryIngestionService = repositoryIngestionService;
        this.repositoryKnowledgeService= repositoryKnowledgeService;
    }


    @PostMapping("/upload")
    public UploadResponse upload( @RequestParam("file")MultipartFile file ) throws  Exception{
           int fileCount = ZipExtractor.countFiles(file);
        RepositoryEntity entity = repositoryService.saveRepository(file.getOriginalFilename() , fileCount);
        fileStorageService.extractZip(file, entity.getId());
        return new UploadResponse(entity.getId(), entity.getName(), fileCount);
    }

    @PostMapping("/{id}/index")
    public RepositoryIndexResponse indexRepository( @PathVariable String id ) throws IOException {
        long milliseconds = System.currentTimeMillis();
        long seconds = milliseconds / 1000;
        log.info("Time" + seconds);
        int segments = repositoryIngestionService.ingestRepository(id);
        milliseconds = System.currentTimeMillis();
         seconds = milliseconds / 1000;
        log.info("Time" + seconds);
        return new RepositoryIndexResponse(id, segments);

    }

    @GetMapping("/{id}/status")
    public RepositoryDetailsResponse status ( @PathVariable String id){
        RepositoryEntity repository =
                repositoryService
                        .getRepository(id);


        return new RepositoryDetailsResponse(
                repository.getId(),
                repository.getName(),
                repository.getStatus(),
                repository.getFileCount(),
                repository.getSegmentCount(),
                repository.getIndexedAt()
        );
    }

    @GetMapping("/{repositoryId}/classes")
    public List<String> classes(
            @PathVariable String repositoryId) {

        return repositoryKnowledgeService
                .listClasses(repositoryId)
                .stream()
                .map(CodeSymbolInfo::name)
                .toList();
    }

    @GetMapping("/{repositoryId}/methods")
    public List<String> methods(@PathVariable String repositoryId, @PathVariable String className){

        return repositoryKnowledgeService
                .listMethods(repositoryId, className)
                .stream()
                .map(CodeMemberInfo::name)
                .toList();

    }

    @GetMapping
    public List<RepositorySummaryDto> repositories() {
        return repositoryService.findAll();
    }


    @DeleteMapping ("/{repositoryId}")
    public ResponseEntity<Void> deleteRepository(@PathVariable String repositoryId){
        repositoryService.deleteRepository(repositoryId);

        return ResponseEntity.noContent().build();
    }





}
