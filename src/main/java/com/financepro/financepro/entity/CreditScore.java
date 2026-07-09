package com.financepro.financepro.entity;

import com.financepro.financepro.enums.RiskCategory;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "credit_scores")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreditScore {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long creditScoreId;

    private Integer score;

    @Enumerated(EnumType.STRING)
    private RiskCategory riskCategory;

    private String remarks;

    @OneToOne
    @JoinColumn(name = "loan_application_id")
    private LoanApplication loanApplication;
}