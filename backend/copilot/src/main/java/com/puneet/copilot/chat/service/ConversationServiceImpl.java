package com.puneet.copilot.chat.service;

import com.puneet.copilot.infrastrcuture.persistence.entity.ConversationEntity;
import com.puneet.copilot.infrastrcuture.persistence.repository.ConversationRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class ConversationServiceImpl
        implements ConversationService {

    private final ConversationRepository repository;

    public ConversationServiceImpl( ConversationRepository repository) {
        this.repository = repository;
    }

    @Override
    public ConversationEntity create( String repositoryId) {

        ConversationEntity conversation = new ConversationEntity();

        conversation.setId(UUID.randomUUID().toString());
        conversation.setRepositoryId(repositoryId);
        conversation.setCreatedAt(LocalDateTime.now());

        return repository.save(conversation);
    }

    @Override
    public ConversationEntity get(String conversationId) {

        return repository.findById(conversationId)
                .orElseThrow(() ->
                        new RuntimeException("Conversation not found"));
    }
}