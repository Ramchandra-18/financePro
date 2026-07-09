package com.financepro.financepro.dto;

import lombok.Data;

@Data
public class LoanApplicationDTO {

    private Double requestedAmount;

    private String loanType;

    private Integer tenureMonths;

    private Double interestRate;

    private String remarks;

    private Long customerId;
}