package com.financepro.financepro.kafka.event;

import java.time.LocalDateTime;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoanCreatedEvent {

    private Long loanId;

    private String loanNumber;

    private Long customerId;

    private Double approvedAmount;

    private LocalDateTime createdAt;

}