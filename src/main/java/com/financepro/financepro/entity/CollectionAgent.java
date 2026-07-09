package com.financepro.financepro.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "collection_agents")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CollectionAgent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long agentId;

    private String agentName;

    private String phoneNumber;

    private String assignedArea;

    private boolean active;
}