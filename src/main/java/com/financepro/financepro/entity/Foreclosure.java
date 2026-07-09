package com.financepro.financepro.entity;

import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "foreclosures")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Foreclosure {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long foreclosureId;

    private Double remainingAmount;

    private Double foreclosureCharges;

    private Double totalPayable;

    private LocalDate closureDate;

    @OneToOne
    @JoinColumn(name = "loan_id")
    private Loan loan;
}