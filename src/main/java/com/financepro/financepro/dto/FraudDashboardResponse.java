package com.financepro.financepro.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FraudDashboardResponse {

    private Long totalCustomers;

    private Long safeCustomers;

    private Long mediumRiskCustomers;

    private Long highRiskCustomers;

    private Long blockedCustomers;

}