package com.example.portfolio.entity;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonManagedReference;

@Entity
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String empCode;

    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "personal_id", nullable = false)
    private PersonalInfo personalInfo;

    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "professional_id", nullable = false)
    private ProfessionalInfo professionalInfo;

    public Employee() {}

    public Employee(String empCode, PersonalInfo personalInfo, ProfessionalInfo professionalInfo) {
        this.empCode = empCode;
        this.personalInfo = personalInfo;
        this.professionalInfo = professionalInfo;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getEmpCode() { return empCode; }
    public void setEmpCode(String empCode) { this.empCode = empCode; }

    public PersonalInfo getPersonalInfo() { return personalInfo; }
    public void setPersonalInfo(PersonalInfo personalInfo) { this.personalInfo = personalInfo; }

    public ProfessionalInfo getProfessionalInfo() { return professionalInfo; }
    public void setProfessionalInfo(ProfessionalInfo professionalInfo) { this.professionalInfo = professionalInfo; }
}
