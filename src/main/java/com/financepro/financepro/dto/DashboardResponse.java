package com.financepro.financepro.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DashboardResponse {

    private Long totalCustomers;

    private Long totalLoans;

    private Double totalLoanAmount;

    private Long totalPayments;

    private Long pendingEmis;

    private Long paidEmis;
}