package com.example.portfolio.controller;

import com.example.portfolio.entity.Project;
import com.example.portfolio.service.ProjectService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    @Autowired
    private ProjectService service;

    @PostMapping("/add/{employeeId}")
    public ResponseEntity<?> add(@PathVariable Long employeeId,
                                 @RequestBody @Valid Project project) {
        try {
            return ResponseEntity.ok(service.addProject(employeeId, project));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/{employeeId}")
    public ResponseEntity<?> get(@PathVariable Long employeeId) {
        try {
            return ResponseEntity.ok(service.getProjects(employeeId));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/delete/{projectId}")
    public ResponseEntity<?> deleteProject(@PathVariable Long projectId) {
        try {
            service.deleteProject(projectId);
            return ResponseEntity.ok("Project deleted with id " + projectId);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PatchMapping("/update/{projectId}")
    public ResponseEntity<?> update(@PathVariable Long projectId,
                                    @RequestBody Project project) {
        try {
            return ResponseEntity.ok(service.updateProject(projectId, project));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
