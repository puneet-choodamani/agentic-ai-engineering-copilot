package com.puneet.copilot.infrastrcuture.persistence.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
public class ConversationEntity {

    @Id
    private String id;

    private String repositoryId;

    private String userId;

    private LocalDateTime createdAt;
}