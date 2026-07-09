package com.financepro.financepro.kafka.event;

import java.time.LocalDateTime;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LoanApprovedEvent {

    private Long loanId;

    private String loanNumber;

    private Long customerId;

    private String customerName;

    private String customerEmail;

    private Double approvedAmount;

    private String approvedBy;

    private LocalDateTime approvedAt;

}