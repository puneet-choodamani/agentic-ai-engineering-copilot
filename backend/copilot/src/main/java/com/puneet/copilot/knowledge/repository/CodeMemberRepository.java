package com.puneet.copilot.knowledge.repository;

import com.puneet.copilot.knowledge.entity.CodeMemberEntity;
import com.puneet.copilot.knowledge.entity.CodeSymbolEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CodeMemberRepository extends JpaRepository<CodeMemberEntity, String> {

    List<CodeMemberEntity> findBySymbolSourceFileRepositoryId(
            String repositoryId);

    Optional<CodeMemberEntity> findBySymbolSourceFileRepositoryIdAndName(
            String repositoryId,
            String name);
    void deleteBySymbol( CodeSymbolEntity symbol);

    List<CodeMemberEntity> findBySymbolSourceFileRepositoryIdAndSymbolName(
            String repositoryId,
            String symbolName);
}
