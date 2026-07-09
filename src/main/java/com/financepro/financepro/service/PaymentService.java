package com.financepro.financepro.service;

import com.financepro.financepro.dto.PaymentDTO;
import com.financepro.financepro.dto.VerifyPaymentRequest;
import com.financepro.financepro.entity.Payment;

public interface PaymentService {

    Payment makePayment(PaymentDTO dto);

    Payment verifyPayment(
            VerifyPaymentRequest request)
            throws Exception;
}