package com.puneet.copilot.ai.tools;

import com.puneet.copilot.ai.context.AgentExecution;
import com.puneet.copilot.ai.context.ConversationContextHolder;
import com.puneet.copilot.knowledge.service.RepositoryKnowledgeService;
import com.puneet.copilot.shared.dto.AgentTool;
import com.puneet.copilot.shared.dto.CodeSymbolInfo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class ListClassesTool {

    private final RepositoryKnowledgeService repositoryKnowledgeService;
    private final AgentExecution execution;

    public List<CodeSymbolInfo> listClasses(){
        String repositoryId =
                ConversationContextHolder
                        .get()
                        .repositoryId();
        log.info("Toolkit repositoryId={}", repositoryId);
        execution.record(
                AgentTool.LIST_CLASSES,
                "Listing repository classes"
        );
        return repositoryKnowledgeService.listClasses(repositoryId);
    }
}
