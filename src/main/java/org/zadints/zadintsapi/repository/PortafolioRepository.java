package org.zadints.zadintsapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.zadints.zadintsapi.entity.project.ProjectEntity;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

public interface PortafolioRepository extends JpaRepository<ProjectEntity, UUID> {
    boolean existsByNameAndLinkRepository(
            String name,
            String linkRepository
    );
}
