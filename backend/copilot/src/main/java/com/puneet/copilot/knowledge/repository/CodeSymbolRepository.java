package com.puneet.copilot.knowledge.repository;

import com.puneet.copilot.knowledge.entity.CodeSymbolEntity;
import com.puneet.copilot.knowledge.entity.SourceFileEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CodeSymbolRepository extends JpaRepository<CodeSymbolEntity, String> {


    List<CodeSymbolEntity> findBySourceFileRepositoryId(
            String repositoryId);

    Optional<CodeSymbolEntity> findBySourceFileRepositoryIdAndName(
            String repositoryId,
            String name);
    List<CodeSymbolEntity> findBySourceFile( SourceFileEntity sourceFile);

    void deleteBySourceFile(SourceFileEntity sourceFile);
}
