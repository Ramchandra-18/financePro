package com.financepro.financepro.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReportSummaryDTO {

    private Long totalCustomers;
    private Long totalLoans;
    private Long activeLoans;
    private Long closedLoans;
    private Long totalPayments;
    private Long totalRecoveryCases;
    private Long totalPenalties;
    private Double totalLoanAmount;
}