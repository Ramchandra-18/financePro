package com.financepro.financepro.dto;

import com.financepro.financepro.enums.PaymentMode;

import lombok.Data;

@Data
public class PaymentDTO {

    private Long emiId;

    private Double amount;

    private PaymentMode paymentMode;
}