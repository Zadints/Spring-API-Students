package org.zadints.zadintsapi.repository;

import org.zadints.zadintsapi.model.entitie.Audit;

public interface AuditRepository {
    void addLogs(Audit audit);
}
