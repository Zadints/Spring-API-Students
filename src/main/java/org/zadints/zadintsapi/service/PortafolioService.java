package org.zadints.zadintsapi.service;

import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Service;
import org.zadints.zadintsapi.dto.project.request.CreateProjectRequest;
import org.zadints.zadintsapi.dto.project.response.ProjectSummaryDtoResponse;
import org.zadints.zadintsapi.dto.user.response.UserSimpleDtoResponse;
import org.zadints.zadintsapi.entity.account.UserEntity;
import org.zadints.zadintsapi.entity.project.ProjectEntity;
import org.zadints.zadintsapi.exceptions.ProjectAnreadyExistException;
import org.zadints.zadintsapi.exceptions.ProjectNotFoundException;
import org.zadints.zadintsapi.repository.PortafolioRepository;
import org.zadints.zadintsapi.repository.UserRepository;

import java.util.*;
import java.util.stream.Collectors;

@Service
//@ActiveProfiles("test")
public class PortafolioService {


    private final PortafolioRepository dbPortafolioRepository;
    private final UserRepository dbUserRepository;

    public PortafolioService(PortafolioRepository sqlitePortafolioRepository, UserRepository dbUserRepository) {
        this.dbPortafolioRepository = sqlitePortafolioRepository;
        this.dbUserRepository = dbUserRepository;
    }


    public Set<ProjectSummaryDtoResponse> getProjects(){

        List<ProjectEntity> projects = dbPortafolioRepository.findAll();
        Set<ProjectSummaryDtoResponse> projectsDto = new HashSet<>();
        for (ProjectEntity p: projects){

            Set<UserSimpleDtoResponse> usersDto =
                    p.getCollaborators().stream().map(
                            u -> new UserSimpleDtoResponse(
                                    u.getUuid(),
                                    u.getUsername()
                            )).collect(Collectors.toSet());


            projectsDto.add(
                    ProjectSummaryDtoResponse.builder()
                            .uuid(p.getUuid())
                            .name(p.getName())
                            .status(p.getStatus())
                            .type(p.getType())
                            .problem(p.getProblem())
                            .solution(p.getSolution())
                            .result(p.getResult())
                            .linkRepository(p.getLinkRepository())
                            .linkImage(p.getLinkImage())
                            .createBy(p.getCreateBy())
                            .createAt(p.getCreateAt())
                            .commits(p.getCommits())
                            .technology(p.getTechnology())
                            .collaborators(usersDto)
                    .build());
        }

        return projectsDto;
    }

    public ProjectSummaryDtoResponse getProject(UUID uuid){
        Optional<ProjectEntity> project = dbPortafolioRepository.findById(uuid);
        if (project.isEmpty()) throw new ProjectNotFoundException("Project " + uuid + " no exist.");

        ProjectEntity p = project.get();

        Set<UserSimpleDtoResponse> usersDto =
                p.getCollaborators().stream().map(
                        u -> new UserSimpleDtoResponse(
                                u.getUuid(),
                                u.getUsername()
                        )).collect(Collectors.toSet());

        return ProjectSummaryDtoResponse.builder()
                .uuid(p.getUuid())
                .name(p.getName())
                .status(p.getStatus())
                .type(p.getType())
                .problem(p.getProblem())
                .solution(p.getSolution())
                .result(p.getResult())
                .linkRepository(p.getLinkRepository())
                .linkImage(p.getLinkImage())
                .createBy(p.getCreateBy())
                .createAt(p.getCreateAt())
                .commits(p.getCommits())
                .technology(p.getTechnology())
                .collaborators(usersDto)
                .build();
    }


    public void createProject(CreateProjectRequest dto){

        if (dbPortafolioRepository.existsByNameAndLinkRepository(dto.name(), dto.linkRepository()))
            throw new ProjectAnreadyExistException("Project " + dto.name() + "already exist");

        Optional<UserEntity> authorOptional = dbUserRepository.findById(dto.createById());

        if (authorOptional.isEmpty())
            throw new

        dbPortafolioRepository.save(
            ProjectEntity.builder()
                    .name(dto.name())
                    .status(dto.status())
                    .type(dto.type())
                    .problem(dto.problem())
                    .solution(dto.solution())
                    .result(dto.result())
                    .linkRepository(dto.linkRepository())
                    .linkImage(dto.linkImage())
                    .createBy()
                    .createAt()
                    .commits()
                    .technology()
                    .collaborators()
                    .build()
        );


        addStackProject(uuidProject, dtect = addProject(dto);o.stack());
        Set<UUID> uuidCollaborators = addCollaborator(dto.collaboratorList());
        addRelationProjectCollaborator(uuidProject, uuidCollaborators);
    }

    private void addRelationProjectCollaborator(UUID project,Set<UUID> uuidCollaborators ){
        for (UUID u: uuidCollaborators){
            dbPortafolioRepository.addRelationProject(project, u);
        }
    }

    public void addStackProject(UUID project, List<String> stack){
        for (String s: stack){
            dbPortafolioRepository.addStackProject(project, s);
        }
    }

    /**
     * Agregar colaborador automaticamente en la db cada
     * que se mencione a uno en cualqueir request
     *
     * @return un Set<UUID>
     */

    private Set<UUID> addCollaborator(List<CollaboratorRequest> dto){

        Set<UUID> uuidCollaborator = new HashSet<>();

        for (CollaboratorRequest c: dto){
            if (dbPortafolioRepository.isExistCollaborator(c.name(), c.link())) continue;
            UUID uuid = UUID.randomUUID();

            dbPortafolioRepository.addCollaborator(new CollaboratorEntity(
                    uuid,
                    c.name(),
                    c.link(),
                    c.description(),
                    c.image()
            ));
            uuidCollaborator.add(uuid);
        }
        return uuidCollaborator;
    }
}
