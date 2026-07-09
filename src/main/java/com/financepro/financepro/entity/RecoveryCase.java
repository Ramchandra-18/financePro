package com.financepro.financepro.entity;

import java.time.LocalDate;

import com.financepro.financepro.enums.RecoveryStatus;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "recovery_cases")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RecoveryCase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long recoveryId;

    private LocalDate createdDate;

    private String remarks;

    @Enumerated(EnumType.STRING)
    private RecoveryStatus status;

    @ManyToOne
    @JoinColumn(name = "loan_id")
    private Loan loan;

    @ManyToOne
    @JoinColumn(name = "agent_id")
    private CollectionAgent agent;
}