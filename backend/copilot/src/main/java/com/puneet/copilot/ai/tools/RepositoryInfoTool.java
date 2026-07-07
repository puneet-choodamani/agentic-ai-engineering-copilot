package com.puneet.copilot.ai.tools;

import com.puneet.copilot.ai.context.AgentExecution;
import com.puneet.copilot.ai.context.ConversationContextHolder;
import com.puneet.copilot.infrastrcuture.persistence.entity.RepositoryEntity;
import com.puneet.copilot.infrastrcuture.persistence.repository.RepositoryJpaRepository;
import com.puneet.copilot.shared.dto.AgentTool;
import com.puneet.copilot.shared.dto.RepositorySummary;
import dev.langchain4j.agent.tool.Tool;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class RepositoryInfoTool {

    private final RepositoryJpaRepository repositoryRepository;
    private final AgentExecution execution;

    public RepositoryInfoTool( RepositoryJpaRepository repositoryRepository , AgentExecution agentExecution ) {
        this.repositoryRepository = repositoryRepository;
        this.execution= agentExecution;
    }

    @Tool("""
        Get repository information such as
        status,
        indexed files,
        indexed segments.
        """)
    public RepositorySummary info( ) {

        log.info("repository info tool called");
        execution.record(
                AgentTool.REPOSITORY_INFO,
                "Loading repository information"
        );

        String repositoryId =
                ConversationContextHolder
                        .get()
                        .repositoryId();

        RepositoryEntity repository =
                repositoryRepository
                        .findById(repositoryId)
                        .orElseThrow();

        return new RepositorySummary(
                repository.getName(),
                repository.getStatus().name(),
                repository.getFileCount(),
                repository.getSegmentCount());
    }
}