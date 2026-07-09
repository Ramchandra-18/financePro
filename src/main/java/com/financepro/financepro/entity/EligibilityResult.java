package com.financepro.financepro.entity;

import com.financepro.financepro.enums.EligibilityStatus;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "eligibility_results")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EligibilityResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long eligibilityId;

    private Double eligibleAmount;

    @Enumerated(EnumType.STRING)
    private EligibilityStatus status;

    private String remarks;

    @OneToOne
    @JoinColumn(name = "loan_application_id")
    private LoanApplication loanApplication;
}