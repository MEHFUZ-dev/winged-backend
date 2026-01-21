package com.example.portfolio.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class Portfolio {

    @Id
    private long id;
    private long staffId;
    private String fullName;
    private String email;
    private String phone;
    private String department;
    private String skills;
    private String github;
    private String linkedin;
    private String startDate;
    private String endDate;

//    @ElementCollection
//    private List<String> userProject;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "project_id", referencedColumnName = "id")
    private ProjectDetails projectDetails;
}
