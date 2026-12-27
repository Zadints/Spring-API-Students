package org.zadints.zadintsapi.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.zadints.zadintsapi.dto.project.request.CreateProjectRequest;
import org.zadints.zadintsapi.dto.project.response.ProjectSummaryDtoResponse;
import org.zadints.zadintsapi.service.PortafolioService;

import java.util.List;
import java.util.Set;
import java.util.UUID;

@RestController
@RequestMapping("/zadints/portafolio")
//@PreAuthorize("denyAll()")
public class PortafolioController {

    private final PortafolioService portafolioService;

    public PortafolioController(PortafolioService portafolioService) {
        this.portafolioService = portafolioService;
    }


    @GetMapping("/projects")
    @PreAuthorize("hasAuthority('ALL')")
    public ResponseEntity<Set<ProjectSummaryDtoResponse>> getProjects() {
        return ResponseEntity.ok(portafolioService.getProjects());
    }

    @PostMapping("/projects")
    public ResponseEntity<Void> createProjects(@Valid @RequestBody CreateProjectRequest project) {
       portafolioService.createProject(project);
       return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/projects/{id}")
    public ResponseEntity<ProjectSummaryDtoResponse> getUser(@PathVariable UUID uid) {
        return ResponseEntity.ok(portafolioService.getProject(uid));
    }

}
