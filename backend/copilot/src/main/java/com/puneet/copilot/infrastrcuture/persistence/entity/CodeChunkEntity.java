package com.puneet.copilot.infrastrcuture.persistence.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "code_chunks")
@Getter
@Setter
public class CodeChunkEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String repositoryId;

    private String filePath;

    private String fileType;

    @Column(columnDefinition = "TEXT")
    private String content;

    @Transient
    private float[] embedding;
}
