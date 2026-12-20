package org.zadints.zadintsapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.zadints.zadintsapi.entity.audit.AuditEntity;

public interface AuditRepository extends JpaRepository<AuditEntity, Long> {
}
