package com.financepro.financepro.entity;

import java.time.LocalDate;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.financepro.financepro.enums.LoanStatus;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "loan_applications")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoanApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long loanApplicationId;

    private Double requestedAmount;

    private String loanType;

    private Integer tenureMonths;

    private Double interestRate;

    private LocalDate applicationDate;

    @Enumerated(EnumType.STRING)
    private LoanStatus status;

    private String remarks;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    @JsonIgnore
    private Customer customer;
    
    @OneToMany(mappedBy = "loanApplication")
    private List<LoanDocument> documents;
}