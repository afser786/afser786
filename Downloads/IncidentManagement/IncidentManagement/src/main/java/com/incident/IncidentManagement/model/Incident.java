package com.incident.IncidentManagement.model;

import  jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Incident {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;
    private String status = "Open"; // OPEN, IN_PROGRESS, CLOSED

    @ManyToOne
    @JoinColumn(name = "user_id")
    private Users createdBy;
}