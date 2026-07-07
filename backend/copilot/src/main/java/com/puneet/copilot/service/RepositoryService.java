package com.puneet.copilot.service;


import com.puneet.copilot.infrastrcuture.persistence.entity.RepositoryEntity;
import com.puneet.copilot.infrastrcuture.persistence.entity.RepositoryStatus;
import com.puneet.copilot.infrastrcuture.persistence.repository.RepositoryJpaRepository;
import com.puneet.copilot.shared.dto.RepositoryResponse;
import com.puneet.copilot.shared.dto.RepositorySummaryDto;
import jakarta.transaction.Transactional;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class RepositoryService {

    private final RepositoryJpaRepository repository;

    private final RepositoryMapper repositoryMapper;

    public RepositoryService( RepositoryJpaRepository repository , RepositoryMapper repositoryMapper) {
        this.repository = repository;
        this.repositoryMapper = repositoryMapper;
    }

    public RepositoryEntity saveRepository(String fileName, int fileCount){

        RepositoryEntity entity = new RepositoryEntity();
        entity.setName(fileName);
        entity.setStatus(RepositoryStatus.UPLOADED);
        entity.setUploadedAt(LocalDateTime.now());
        entity.setFileCount(fileCount);
        entity.setIndexedAt(LocalDateTime.now());
        return repository.save(entity);

    }

    public RepositoryEntity getRepository( String id ) {
        return repository.findById(id).orElseThrow();
    }

    public List<RepositorySummaryDto> findAll() {

        return repository.findAll()
                .stream()
                .map(repositoryMapper::toSummary)
                .toList();

    }

    @Transactional
    public void deleteRepository(String repositoryId){
        repository.deleteById(repositoryId);
    }




}
