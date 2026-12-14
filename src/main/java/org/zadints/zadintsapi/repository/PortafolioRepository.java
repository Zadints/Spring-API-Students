package org.zadints.zadintsapi.repository;

import org.zadints.zadintsapi.entity.project.CollaboratorEntity;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

public interface PortafolioRepository {
    Map<String, List<String>> getStackProject();
    Map<String,List<CollaboratorEntity>> getCollaborator();
    List<Project> getProjects();
    boolean isExistProject(String projectName, String repository);
    Optional<Project> getProject(String uuid);
    boolean isExistCollaborator(String name, String link);
    void addCollaborator(CollaboratorEntity collaborator);
    void addProject(Project project);
    void addRelationProject(UUID project, UUID uuidCollaborators);
    void addStackProject(UUID project, String stack);
}
