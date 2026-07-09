package com.financepro.financepro.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FraudCheckResponse {

    private Long customerId;

    private Integer fraudScore;

    private String riskLevel;

    private boolean duplicatePan;

    private boolean duplicateAadhaar;

    private boolean multipleActiveLoans;

    private boolean incomeMismatch;

    private boolean kycPending;

    private boolean lowCreditScore;

    private String recommendation;

}