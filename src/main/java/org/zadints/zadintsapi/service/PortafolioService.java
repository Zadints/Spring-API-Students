package org.zadints.zadintsapi.service;

import org.springframework.stereotype.Service;
import org.zadints.zadintsapi.dto.project.request.project.CollaboratorRequest;
import org.zadints.zadintsapi.dto.project.request.project.CreateProjectRequest;
import org.zadints.zadintsapi.exceptions.ProjectAnreadyExistException;
import org.zadints.zadintsapi.model.entitie.Collaborator;
import org.zadints.zadintsapi.exceptions.ProjectNotFoundException;
import org.zadints.zadintsapi.model.entitie.Project;
import org.zadints.zadintsapi.model.repository.PortafolioRepository;

import java.util.*;

@Service
//@ActiveProfiles("test")
public class PortafolioService {


    private final PortafolioRepository sqlitePortafolioRepository;

    public PortafolioService(PortafolioRepository sqlitePortafolioRepository) {
        this.sqlitePortafolioRepository = sqlitePortafolioRepository;
    }


    public List<Project> getProjects(){

        List<Project> projects = sqlitePortafolioRepository.getProjects();
        Map<String, List<String>>  stacks = sqlitePortafolioRepository.getStackProject();
        Map<String, List<Collaborator>> collaborators = sqlitePortafolioRepository.getCollaborator();


        for (Project p : projects){
            p.setStack(stacks.get(p.getUuid()));
            p.setCollaboratorList(collaborators.get(p.getUuid()));
        }

        return projects;
    }

    public Project getProject(String uuid){
        Optional<Project> project= sqlitePortafolioRepository.getProject(uuid);
        if (project.isEmpty()) throw new ProjectNotFoundException("Project " + uuid + " no exist.");
        return project.get();
    }


    public void createProject(CreateProjectRequest dto){

        UUID uuidProject = addProject(dto);
        addStackProject(uuidProject, dto.stack());
        Set<UUID> uuidCollaborators = addCollaborator(dto.collaboratorList());
        addRelationProjectCollaborator(uuidProject, uuidCollaborators);
    }

    private UUID addProject(CreateProjectRequest dto){

        if (sqlitePortafolioRepository.isExistProject(dto.name(), dto.repository())){
            throw new ProjectAnreadyExistException("Project " + dto.name() + "already exist");
        }
        UUID uuid = UUID.randomUUID();

        sqlitePortafolioRepository.addProject(new Project(
                uuid, dto.name(), dto.status(), dto.type(), dto.problem(), dto.solution(),
                dto.result(), dto.repository(), dto.image(), dto.create_by(), dto.createAt(), dto.commits()
        ));
        return uuid;
    }

    private void addRelationProjectCollaborator(UUID project,Set<UUID> uuidCollaborators ){
        for (UUID u: uuidCollaborators){
            sqlitePortafolioRepository.addRelationProject(project, u);
        }
    }

    public void addStackProject(UUID project, List<String> stack){
        for (String s: stack){
            sqlitePortafolioRepository.addStackProject(project, s);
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
            if (sqlitePortafolioRepository.isExistCollaborator(c.name(), c.link())) continue;
            UUID uuid = UUID.randomUUID();

            sqlitePortafolioRepository.addCollaborator(new Collaborator(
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
