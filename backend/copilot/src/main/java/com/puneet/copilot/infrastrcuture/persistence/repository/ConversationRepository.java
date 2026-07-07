package com.puneet.copilot.infrastrcuture.persistence.repository;

import com.puneet.copilot.infrastrcuture.persistence.entity.ConversationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ConversationRepository
        extends JpaRepository<ConversationEntity, String> {
}