package com.financepro.financepro.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.financepro.financepro.dto.CreateOrderRequest;
import com.financepro.financepro.dto.PaymentDTO;
import com.financepro.financepro.dto.VerifyPaymentRequest;
import com.financepro.financepro.entity.Payment;
import com.financepro.financepro.service.PaymentService;
import com.financepro.financepro.service.RazorpayService;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;
    @Autowired
    private RazorpayService razorpayService;

    @PostMapping
    public Payment makePayment(
            @RequestBody PaymentDTO dto) {

        return paymentService.makePayment(dto);
    }
    @PostMapping("/create-order")
    public Object createOrder(
            @RequestBody CreateOrderRequest request)
            throws Exception {

        return razorpayService.createOrder(
                request);
    }
    @PostMapping("/verify")
    public Payment verifyPayment(
            @RequestBody VerifyPaymentRequest request)
            throws Exception {

        return paymentService.verifyPayment(request);
    }
}