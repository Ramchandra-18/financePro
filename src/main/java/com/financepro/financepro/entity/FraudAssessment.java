package com.financepro.financepro.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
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
@Table(name = "fraud_assessments")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FraudAssessment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long fraudId;

    @OneToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    private Integer fraudScore;

    private String riskLevel;

    private Boolean duplicatePan;

    private Boolean duplicateAadhaar;

    private Boolean multipleActiveLoans;

    private Boolean incomeMismatch;

    private Boolean kycPending;

    private Boolean lowCreditScore;

    private String recommendation;

    private LocalDateTime checkedAt;
}