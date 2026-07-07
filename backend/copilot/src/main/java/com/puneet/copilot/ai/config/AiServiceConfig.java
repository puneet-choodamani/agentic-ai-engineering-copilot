package com.puneet.copilot.ai.config;


import com.puneet.copilot.ai.assistant.CodeAssistant;
import com.puneet.copilot.ai.tools.*;
import dev.langchain4j.memory.chat.ChatMemoryProvider;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.service.AiServices;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AiServiceConfig {

    @Bean
    CodeAssistant codeAssistant(
            ChatModel chatModel,
            ChatMemoryProvider memoryProvider,

            ReadFileTool readFileTool,
            SemanticSearchTool semanticSearchTool,
            RepositoryInfoTool repositoryInfoTool,
            FindFileTool findFileTool,
            RepositoryToolKit repositoryToolKit ) {

        return AiServices.builder(CodeAssistant.class)
                .chatModel(chatModel).tools(
                        repositoryToolKit,
                        readFileTool,
                        semanticSearchTool,
                        repositoryInfoTool, findFileTool)
                .chatMemoryProvider(memoryProvider)

                .build();
    }

}
