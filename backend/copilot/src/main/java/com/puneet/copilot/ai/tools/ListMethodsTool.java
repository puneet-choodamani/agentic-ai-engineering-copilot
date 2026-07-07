package com.puneet.copilot.ai.tools;

import com.puneet.copilot.ai.context.AgentExecution;
import com.puneet.copilot.ai.context.ConversationContextHolder;
import com.puneet.copilot.knowledge.service.RepositoryKnowledgeService;
import com.puneet.copilot.shared.dto.AgentTool;
import com.puneet.copilot.shared.dto.CodeMemberInfo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class ListMethodsTool {

    private final RepositoryKnowledgeService repositoryKnowledgeService;
    private final AgentExecution execution;

    public List<CodeMemberInfo> listMethods( String className){

        String repositoryId =
                ConversationContextHolder
                        .get()
                        .repositoryId();
        log.info("ListMethodsTool repository={} class={}",
                repositoryId,
                className);
        execution.record(
                AgentTool.LIST_METHODS,
                "Reading methods of " + className
        );
        return repositoryKnowledgeService.listMethods(repositoryId, className);

    }
}
