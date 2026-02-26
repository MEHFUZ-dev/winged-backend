package com.example.portfolio.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "portfolio")
public class Portfolio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ------------------ SKILLS ------------------

    @ElementCollection
    @CollectionTable(
            name = "portfolio_skills",
            joinColumns = @JoinColumn(name = "portfolio_id")
    )
    @Column(name = "skill", nullable = false)
    @NotEmpty(message = "Skills list cannot be empty")
    @Size(min = 1, max = 20, message = "You can add 1 to 20 skills only")
    private List<@NotBlank(message = "Skill cannot be blank") String> skills;

    // ------------------ DESIGNATION ------------------

    @NotBlank(message = "Portfolio designation is required")
    @Size(min = 2, max = 50, message = "Designation must be 2 to 50 characters")
    @Column(nullable = false)
    private String designation;

    // ------------------ SUMMARY ------------------

    @Column(columnDefinition = "TEXT")
    @Size(max = 2000, message = "Summary can be maximum 2000 characters")
    private String summary;

    // ------------------ PROJECTS ------------------

    @OneToMany(
            mappedBy = "portfolio",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    @JsonManagedReference
    @Valid
    private List<Project> projects;

    // ------------------ HELPER METHOD ------------------

    public void setProjects(List<Project> projects) {
        this.projects = projects;
        if (projects != null) {
            projects.forEach(project -> project.setPortfolio(this));
        }
    }
}
