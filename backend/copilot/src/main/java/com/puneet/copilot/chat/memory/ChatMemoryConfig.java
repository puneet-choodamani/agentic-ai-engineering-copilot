package com.puneet.copilot.chat.memory;


import dev.langchain4j.memory.chat.ChatMemoryProvider;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ChatMemoryConfig {

    @Bean
    ChatMemoryProvider chatMemoryProvider(DatabaseChatMemoryStore store){


        return memoryId ->

                MessageWindowChatMemory.builder()

                        .id(memoryId)

                        .maxMessages(20)

                        .chatMemoryStore(store)

                        .build();
    }
}
