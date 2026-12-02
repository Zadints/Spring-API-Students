package org.zadints.zadintsapi.model.repository;

import org.zadints.zadintsapi.model.entitie.Collaborator;
import org.zadints.zadintsapi.model.entitie.Project;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

public interface PortafolioRepository {
    Map<String, List<String>> getStackProject();
    Map<String,List<Collaborator>> getCollaborator();
    List<Project> getProjects();
    boolean isExistProject(String projectName, String repository);
    Optional<Project> getProject(String uuid);
    boolean isExistCollaborator(String name, String link);
    void addCollaborator(Collaborator collaborator);
    void addProject(Project project);
    void addRelationProject(UUID project, UUID uuidCollaborators);
    void addStackProject(UUID project, String stack);
}
