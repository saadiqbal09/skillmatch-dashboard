package com.skillmatch.model;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Entity
@Data
public class Student {
    @Id @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String name;
    private String email;
    private Double gpa;
    private String workAuthStatus;
    @ElementCollection
    private List<String> skills;
}
