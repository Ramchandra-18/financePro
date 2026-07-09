package com.financepro.financepro.entity;

import java.time.LocalDate;

import com.financepro.financepro.enums.LoanAccountStatus;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "loans")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Loan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long loanId;

    @Column(unique = true)
    private String loanNumber;

    private Double approvedAmount;

    private Double interestRate;

    private Integer tenureMonths;

    private LocalDate startDate;

    private LocalDate endDate;

    @Enumerated(EnumType.STRING)
    private LoanAccountStatus loanStatus;

    @OneToOne
    @JoinColumn(name = "loan_application_id")
    private LoanApplication loanApplication;
}