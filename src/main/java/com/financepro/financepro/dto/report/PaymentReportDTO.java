package com.financepro.financepro.dto.report;

import java.time.LocalDate;

import com.financepro.financepro.enums.PaymentMode;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaymentReportDTO {

    private Long paymentId;
    private Double amount;
    private LocalDate paymentDate;
    private PaymentMode paymentMode;
}