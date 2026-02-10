package com.example.portfolio.service;

import com.example.portfolio.entity.Employee;
import com.example.portfolio.entity.Portfolio;
import com.example.portfolio.entity.Project;
import com.example.portfolio.repository.EmployeeRepository;
import com.example.portfolio.repository.ProjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private ProjectRepository projectRepository;

    public Project addProject(Long employeeId, Project project) {
        try {

            if (employeeId == null) {
                throw new RuntimeException("EmployeeId must not be null");
            }

            if (project == null) {
                throw new RuntimeException("Project must not be null");
            }

            Employee employee = employeeRepository.findByEmployeeId(employeeId)
                    .orElseThrow(() -> new RuntimeException("Employee not found with employeeId " + employeeId));

            Portfolio portfolio = employee.getPortfolio();

            if (portfolio == null) {
                throw new RuntimeException("Portfolio not found for employeeId " + employeeId);
            }

            project.setPortfolio(portfolio);

            return projectRepository.save(project);

        } catch (RuntimeException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    public List<Project> getProjects(Long employeeId) {
        try {

            if (employeeId == null) {
                throw new RuntimeException("EmployeeId must not be null");
            }

            Employee employee = employeeRepository.findByEmployeeId(employeeId)
                    .orElseThrow(() -> new RuntimeException("Employee not found with employeeId " + employeeId));

            Portfolio portfolio = employee.getPortfolio();

            if (portfolio == null) {
                throw new RuntimeException("Portfolio not found for employeeId " + employeeId);
            }

            return portfolio.getProjects();

        } catch (RuntimeException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    public void deleteProject(Long projectId) {
        try {

            if (projectId == null) {
                throw new RuntimeException("Project id must not be null");
            }

            Project project = projectRepository.findById(projectId)
                    .orElseThrow(() -> new RuntimeException("Project not found with id " + projectId));

            projectRepository.delete(project);

        } catch (RuntimeException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    public Project updateProject(Long projectId, Project newProject) {
        try {

            if (projectId == null) {
                throw new RuntimeException("Project id must not be null");
            }

            Project existing = projectRepository.findById(projectId)
                    .orElseThrow(() -> new RuntimeException("Project not found with id " + projectId));

            if (newProject.getProjectName() != null)
                existing.setProjectName(newProject.getProjectName());

            if (newProject.getDescription() != null)
                existing.setDescription(newProject.getDescription());

            if (newProject.getTechStack() != null)
                existing.setTechStack(newProject.getTechStack());

            if (newProject.getStartDate() != null)
                existing.setStartDate(newProject.getStartDate());

            if (newProject.getEndDate() != null)
                existing.setEndDate(newProject.getEndDate());

            return projectRepository.save(existing);

        } catch (RuntimeException e) {
            throw new RuntimeException(e.getMessage());
        }
    }
}
