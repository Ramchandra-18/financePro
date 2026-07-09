package com.financepro.financepro.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DashboardSummaryDTO {

    private Long totalCustomers;
    private Long totalLoans;
    private Long activeLoans;
    private Long closedLoans;
    private Long totalPenalties;
    private Long totalEmis;
}