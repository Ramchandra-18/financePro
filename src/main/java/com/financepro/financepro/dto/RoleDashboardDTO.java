package com.financepro.financepro.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RoleDashboardDTO {

    private String role;

    private Long totalCustomers;

    private Long totalLoans;

    private Long activeLoans;

    private Long closedLoans;

    private Long totalPayments;

    private Long recoveryCases;
}