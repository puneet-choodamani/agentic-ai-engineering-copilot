package com.puneet.copilot.shared.dto;

import com.puneet.copilot.infrastrcuture.persistence.entity.RepositoryStatus;

import java.time.LocalDateTime;

public record RepositorySummaryDto(

        String id,

        String repositoryName,

        RepositoryStatus status,

        int fileCount,

        int segmentCount,

        LocalDateTime indexedAt

) {}