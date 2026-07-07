package com.puneet.copilot.service;

import com.puneet.copilot.infrastrcuture.persistence.entity.RepositoryEntity;
import com.puneet.copilot.shared.dto.RepositorySummaryDto;
import org.springframework.stereotype.Component;

@Component
public class RepositoryMapper {

    public RepositorySummaryDto toSummary( RepositoryEntity repositoryEntity ) {

        return new RepositorySummaryDto(repositoryEntity.getId(), repositoryEntity.getName(),
                repositoryEntity.getStatus(), repositoryEntity.getFileCount(),
                repositoryEntity.getSegmentCount()!=null? repositoryEntity.getSegmentCount() : 0
                , repositoryEntity.getIndexedAt());

    }
}
