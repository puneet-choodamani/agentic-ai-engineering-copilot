package com.puneet.copilot.knowledge.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "source_file")
@Getter
@Setter
public class SourceFileEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String repositoryId;

    private String relativePath;

    private String language;

    private String checkSum;

    private LocalDateTime indexedAt;


}
