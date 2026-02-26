package com.example.portfolio.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import lombok.*;

import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "project")
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ------------------ BASIC DETAILS ------------------

    @NotBlank(message = "Project name is required")
    @Size(min = 3, max = 100, message = "Project name must be 3 to 100 characters")
    @Column(nullable = false)
    private String projectName;

    @NotBlank(message = "Project description is required")
    @Size(min = 10, max = 500, message = "Description must be 10 to 500 characters")
    @Column(nullable = false)
    private String description;

    @NotBlank(message = "Tech stack is required")
    @Size(min = 2, max = 100, message = "Tech stack must be 2 to 100 characters")
    @Column(nullable = false)
    private String techStack;

    // ------------------ SUMMARY ------------------

    @Column(length = 1000)
    private String summary;

    // ------------------ IMAGE (UNCHANGED AS REQUESTED) ------------------

    @Lob
    @Column(columnDefinition = "LONGBLOB")
    private byte[] image;

    // ------------------ DATES ------------------

    @Temporal(TemporalType.DATE)
    private Date startDate;

    @Temporal(TemporalType.DATE)
    private Date endDate;

    // ------------------ RELATIONSHIP ------------------

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "portfolio_id", nullable = false)
    @JsonBackReference
    private Portfolio portfolio;
}
