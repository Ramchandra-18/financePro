package com.financepro.financepro.dto;

import lombok.Data;

@Data
public class VerifyPaymentRequest {

    private Long emiId;

    private Double amount;

    private String razorpayOrderId;

    private String razorpayPaymentId;

    private String razorpaySignature;
    
    
}