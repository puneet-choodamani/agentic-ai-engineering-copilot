package com.puneet.copilot.infrastrcuture.persistence.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "repositories")
@Getter
@Setter
public class RepositoryEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String name;

    private Integer fileCount;

    private Integer segmentCount;

    @Enumerated(EnumType.STRING)
    private RepositoryStatus status;

    private LocalDateTime uploadedAt;

    private LocalDateTime indexedAt;

}


