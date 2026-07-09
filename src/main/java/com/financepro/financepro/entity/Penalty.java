package com.financepro.financepro.entity;

import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "penalties")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Penalty {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long penaltyId;

    private Double penaltyAmount;

    private String reason;

    private LocalDate penaltyDate;

    @ManyToOne
    @JoinColumn(name = "emi_id")
    private EmiSchedule emiSchedule;
}