package com.financepro.financepro.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LoanCalculatorResponse {

    private Double monthlyEmi;

    private Double totalInterest;

    private Double totalAmountPayable;
}