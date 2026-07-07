package com.puneet.copilot.ai.tools;

import com.puneet.copilot.ai.context.AgentExecution;
import com.puneet.copilot.ai.context.ConversationContextHolder;
import com.puneet.copilot.knowledge.service.RepositoryKnowledgeService;
import com.puneet.copilot.shared.dto.AgentTool;
import com.puneet.copilot.shared.dto.CodeSymbolInfo;
import com.puneet.copilot.shared.dto.ToolName;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class FindClassTool {

    private final RepositoryKnowledgeService repositoryKnowledgeService;

    private final AgentExecution execution;

    public CodeSymbolInfo findClass(  String className ) {
        String repositoryId =
                ConversationContextHolder
                        .get()
                        .repositoryId();

        log.info("FindClassTool repository={} class={}",
                repositoryId,
                className);

        execution.record(
                AgentTool.FIND_CLASS,
                "Searching for ' " + className
                 + "'"
        );

        CodeSymbolInfo codeSymbolInfo = null;
        try {
            codeSymbolInfo = repositoryKnowledgeService.findClass(repositoryId, className);
        } catch (Exception e) {
            new RuntimeException("Class not found");
        }

        return codeSymbolInfo;
    }
}
