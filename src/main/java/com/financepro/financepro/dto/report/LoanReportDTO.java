package com.financepro.financepro.dto.report;

import com.financepro.financepro.enums.LoanAccountStatus;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoanReportDTO {

    private Long loanId;

    private String customerName;

    private Double approvedAmount;

    private LoanAccountStatus loanStatus;
}