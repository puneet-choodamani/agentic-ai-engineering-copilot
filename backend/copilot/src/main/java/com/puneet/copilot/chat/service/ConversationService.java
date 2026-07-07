package com.puneet.copilot.chat.service;

import com.puneet.copilot.infrastrcuture.persistence.entity.ConversationEntity;

public interface ConversationService {

    ConversationEntity create( String repositoryId);

    ConversationEntity get(String conversationId);
}