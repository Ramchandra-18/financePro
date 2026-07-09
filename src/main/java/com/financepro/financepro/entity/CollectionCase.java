package com.financepro.financepro.entity;
import com.financepro.financepro.enums.CollectionStatus;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;

import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
@Entity
@Table(name="collections")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CollectionCase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long caseId;

    private String agentName;

    private String remarks;

    @Enumerated(EnumType.STRING)
    private CollectionStatus status;

    @OneToOne
    @JoinColumn(name="penalty_id")
    private Penalty penalty;
}