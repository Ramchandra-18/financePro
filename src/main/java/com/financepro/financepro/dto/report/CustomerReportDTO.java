package com.financepro.financepro.dto.report;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CustomerReportDTO {

    private Long customerId;
    private String customerName;
    private String panNumber;
    private Double monthlyIncome;
}