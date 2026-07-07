package com.puneet.copilot.ai.tools;


import com.puneet.copilot.ai.context.AgentExecution;
import com.puneet.copilot.ai.context.ConversationContextHolder;
import com.puneet.copilot.knowledge.service.RepositoryKnowledgeService;
import com.puneet.copilot.shared.dto.AgentTool;
import com.puneet.copilot.shared.dto.CodeMemberInfo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class FindMethodTool {


    private final RepositoryKnowledgeService repositoryKnowledgeService;
    private final AgentExecution execution;

    public CodeMemberInfo findMethod( String methodName){

        String repositoryId =
                ConversationContextHolder
                        .get()
                        .repositoryId();
        log.info("FindMethodTool repository={} method={}",
                repositoryId,
                methodName);
        execution.record(
                AgentTool.FIND_METHOD,
                "Listing repository method"
        );
        return repositoryKnowledgeService
                .findMethod(repositoryId, methodName);

    }
}
