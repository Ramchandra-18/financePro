package com.financepro.financepro.kafka.event;

import java.time.LocalDateTime;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentSuccessEvent {

    private Long paymentId;

    private Long loanId;

    private Long customerId;

    private String customerName;

    private String customerEmail;

    private Double amount;

    private String paymentReference;

    private LocalDateTime paymentTime;

}