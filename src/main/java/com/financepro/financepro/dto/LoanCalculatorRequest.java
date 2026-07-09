package com.financepro.financepro.dto;

import lombok.Data;

@Data
public class LoanCalculatorRequest {

    private Double loanAmount;

    private Double interestRate;

    private Integer tenureMonths;
}