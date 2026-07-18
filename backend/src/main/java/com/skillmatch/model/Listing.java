package com.skillmatch.model;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Entity
@Data
public class Listing {
    @Id @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String title;
    private String company;
    private String location;
    private String workMode;
    @ElementCollection
    private List<String> requiredSkills;
    private Double minGpa;
    private Boolean visaSponsorshipRequired;
    private String applyUrl;
    private String source;
}
