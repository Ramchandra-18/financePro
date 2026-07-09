package com.financepro.financepro.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DashboardAnalyticsResponse {

    private Long totalCustomers;

    private Long totalLoanApplications;

    private Long totalLoans;

    private Long activeLoans;

    private Long closedLoans;

    private Double totalLoanAmount;

    private Double totalPayments;

    private Double totalPenalties;

    private Long totalRecoveryCases;

    private Double averageLoanAmount;

    private Double approvalRate;

    private Double recoveryRate;

    private Double defaultRate;

}