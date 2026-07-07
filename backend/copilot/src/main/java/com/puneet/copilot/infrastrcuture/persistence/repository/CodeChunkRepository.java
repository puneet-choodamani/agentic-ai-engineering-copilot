package com.puneet.copilot.infrastrcuture.persistence.repository;

import com.puneet.copilot.infrastrcuture.persistence.entity.CodeChunkEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CodeChunkRepository extends JpaRepository<CodeChunkEntity, String> {

    List<CodeChunkEntity> findByRepositoryId( String repositoryId );


    void deleteByRepositoryId(
            String repositoryId);
}
