package com.puneet.copilot.knowledge.repository;

import com.puneet.copilot.knowledge.entity.SourceFileEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SourceFileRepository extends JpaRepository<SourceFileEntity, String> {

    List<SourceFileEntity> findByRepositoryId( String repositoryId);

    void deleteByRepositoryId(String repositoryId);

    Optional<SourceFileEntity> findByRepositoryIdAndRelativePath(
            String repositoryId,
            String relativePath);


}
