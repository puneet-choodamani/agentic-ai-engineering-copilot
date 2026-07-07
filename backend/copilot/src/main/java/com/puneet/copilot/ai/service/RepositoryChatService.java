package com.puneet.copilot.ai.service;


import com.puneet.copilot.ai.assistant.CodeAssistant;
import com.puneet.copilot.ai.context.AgentExecution;
import com.puneet.copilot.ai.context.ConversationContext;
import com.puneet.copilot.ai.context.ConversationContextHolder;
import com.puneet.copilot.chat.service.ConversationService;
import com.puneet.copilot.infrastrcuture.persistence.entity.ConversationEntity;
import com.puneet.copilot.shared.dto.AgentTool;
import com.puneet.copilot.shared.dto.ChatRequest;
import com.puneet.copilot.shared.dto.ChatResponse;
import org.springframework.stereotype.Service;

@Service
public class RepositoryChatService {


    private final ConversationService conversationService;

    private final CodeAssistant codeAssistant;
    private final AgentExecution execution;

    public RepositoryChatService( ConversationService conversationService, CodeAssistant codeAssistant,
                                  AgentExecution agentExecution ) {

        this.conversationService = conversationService;
        this.codeAssistant = codeAssistant;
        this.execution = agentExecution;
    }

    public ChatResponse chat( ChatRequest request ) {

        String conversationId = request.conversationId();
        execution.clear();

        if (conversationId == null || conversationId.isBlank()) {

            ConversationEntity conversation =
                    conversationService.create(
                            request.repositoryId());

            conversationId = conversation.getId();
        }

        ConversationContextHolder.set(
                new ConversationContext(
                        conversationId,
                        request.repositoryId()));

        try {



            String answer =
                    codeAssistant.answer(
                            conversationId,
                            request.question());

            execution.record(
                    AgentTool.GEMINI,
                    "Synthesizing final answer"
            );

            return new ChatResponse(
                    conversationId,
                    answer, execution.steps());

        } finally {
            execution.clear();
            ConversationContextHolder.clear();
        }
    }
}
