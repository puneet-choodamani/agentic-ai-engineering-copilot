package com.puneet.copilot.chat.memory;

import com.puneet.copilot.ai.memory.ChatMemoryRepository;
import dev.langchain4j.data.message.ChatMessage;
import dev.langchain4j.data.message.ChatMessageDeserializer;
import dev.langchain4j.data.message.ChatMessageSerializer;
import dev.langchain4j.store.memory.chat.ChatMemoryStore;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DatabaseChatMemoryStore implements ChatMemoryStore {

    private final ChatMemoryRepository repository;

    public DatabaseChatMemoryStore( ChatMemoryRepository chatMemoryRepository ) {
        this.repository = chatMemoryRepository;
    }

    @Override
    public List<ChatMessage> getMessages( Object memoryId ) {

        return repository.findById(memoryId.toString()).map(ChatMemoryEntity::getMessages).
                map(ChatMessageDeserializer::messagesFromJson).orElse(List.of());
    }

    @Override
    public void updateMessages( Object memoryId, List<ChatMessage> messages ) {
        ChatMemoryEntity entity =
                repository.findById(memoryId.toString())
                        .orElseGet(ChatMemoryEntity::new);

        entity.setConversationId(memoryId.toString());

        entity.setMessages(
                ChatMessageSerializer.messagesToJson(messages));

        repository.save(entity);
    }

    @Override
    public void deleteMessages( Object memoryId ) {
        repository.deleteById(memoryId.toString());
    }
}
