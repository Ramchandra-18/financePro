package com.financepro.financepro.kafka.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.financepro.financepro.kafka.constants.KafkaTopics;
import com.financepro.financepro.kafka.event.PaymentSuccessEvent;
import com.financepro.financepro.service.EmailService;

@Service
public class PaymentEmailConsumer {

    private final EmailService emailService;

    public PaymentEmailConsumer(
            EmailService emailService) {

        this.emailService = emailService;
    }

    @KafkaListener(
            topics = KafkaTopics.PAYMENT_SUCCESS,
            groupId = "payment-email-group")
    public void consume(
            PaymentSuccessEvent event) {

        emailService.sendEmail(

                event.getCustomerEmail(),

                "Payment Successful",

                "Dear "
                        + event.getCustomerName()

                        + "\n\nWe have received your EMI payment."

                        + "\nAmount : ₹"
                        + event.getAmount()

                        + "\nReference : "
                        + event.getPaymentReference()

                        + "\n\nThank You.");

    }

}