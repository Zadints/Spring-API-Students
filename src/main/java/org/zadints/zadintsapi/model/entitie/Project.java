package org.zadints.zadintsapi.model.entitie;

import org.zadints.zadintsapi.model.enums.ProjectStatus;
import org.zadints.zadintsapi.model.enums.ProjectType;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public class Project {
    private final UUID uuid;
    private String name;
    private ProjectStatus status;
    private ProjectType type;

    private String problem;
    private String solution;
    private String result;

    private String repository;
    private byte[] image;

    private String createBy;
    private LocalDate createAt;
    private int commits;

    private List<String> stack;
    private List<Collaborator> collaboratorList;

    public Project(UUID uuid, String name, ProjectStatus status, ProjectType type, String problem, String solution, String result, String repository, byte[] image, String createBy, LocalDate createAt, int commits) {
        this.uuid = uuid;
        this.name = name;
        this.status = status;
        this.type = type;
        this.problem = problem;
        this.solution = solution;
        this.result = result;
        this.repository = repository;
        this.image = image;
        this.createBy = createBy;
        this.createAt = createAt;
        this.commits = commits;
    }

    public void setStack(List<String> stack) {
        this.stack = stack;
    }

    public void setCollaboratorList(List<Collaborator> collaboratorList) {
        this.collaboratorList = collaboratorList;
    }

    public UUID getUuid() {
        return uuid;
    }

    public String getName() {
        return name;
    }

    public ProjectStatus getStatus() {
        return status;
    }

    public ProjectType getType() {
        return type;
    }

    public String getProblem() {
        return problem;
    }

    public String getSolution() {
        return solution;
    }

    public String getResult() {
        return result;
    }

    public String getRepository() {
        return repository;
    }

    public byte[] getImage() {
        return image;
    }

    public String getCreateBy() {
        return createBy;
    }

    public LocalDate getCreateAt() {
        return createAt;
    }

    public int getCommits() {
        return commits;
    }

    public List<String> getStack() {
        return stack;
    }

    public List<Collaborator> getCollaboratorList() {
        return collaboratorList;
    }
}
