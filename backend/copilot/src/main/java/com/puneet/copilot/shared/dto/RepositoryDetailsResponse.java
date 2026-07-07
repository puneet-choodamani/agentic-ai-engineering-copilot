package com.puneet.copilot.shared.dto;

import com.puneet.copilot.infrastrcuture.persistence.entity.RepositoryStatus;

import java.time.LocalDateTime;

public record RepositoryDetailsResponse(
        String id,

        String repositoryName,

        RepositoryStatus status,

        int fileCount,

        int segmentCount,

        LocalDateTime indexedAt
) {}