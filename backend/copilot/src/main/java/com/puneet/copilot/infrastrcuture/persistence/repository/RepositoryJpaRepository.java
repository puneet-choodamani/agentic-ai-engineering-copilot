package com.puneet.copilot.infrastrcuture.persistence.repository;


import com.puneet.copilot.infrastrcuture.persistence.entity.RepositoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RepositoryJpaRepository extends JpaRepository<RepositoryEntity, String> {
}
