package com.financepro.financepro.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoanStatementDTO {

    private String loanNumber;

    private String customerName;

    private Double approvedAmount;

    private Integer totalEmis;

    private Long paidEmis;

    private Long pendingEmis;

    private Long penalties;

    private Double outstandingBalance;
}