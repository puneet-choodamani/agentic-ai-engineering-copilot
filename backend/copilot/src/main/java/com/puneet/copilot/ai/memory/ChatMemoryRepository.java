package com.puneet.copilot.ai.memory;

import com.puneet.copilot.chat.memory.ChatMemoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ChatMemoryRepository extends JpaRepository<ChatMemoryEntity, String> {
}
