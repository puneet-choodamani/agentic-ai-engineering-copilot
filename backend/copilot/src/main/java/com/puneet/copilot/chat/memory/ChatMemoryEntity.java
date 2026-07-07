package com.puneet.copilot.chat.memory;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "chat_memory")
@Getter
@Setter
public class ChatMemoryEntity {

    @Id
    private String conversationId;

    @Column(columnDefinition = "TEXT")
    private String messages;
}
