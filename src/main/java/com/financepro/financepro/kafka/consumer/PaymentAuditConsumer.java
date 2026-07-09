package com.financepro.financepro.kafka.consumer;

import java.time.LocalDateTime;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.financepro.financepro.entity.AuditLog;
import com.financepro.financepro.kafka.constants.KafkaTopics;
import com.financepro.financepro.kafka.event.PaymentSuccessEvent;
import com.financepro.financepro.repository.AuditLogRepository;

@Service
public class PaymentAuditConsumer {

    private final AuditLogRepository auditLogRepository;

    public PaymentAuditConsumer(
            AuditLogRepository repository) {

        this.auditLogRepository = repository;
    }

    @KafkaListener(
            topics = KafkaTopics.PAYMENT_SUCCESS,
            groupId = "payment-audit-group")
    public void consume(
            PaymentSuccessEvent event) {

        auditLogRepository.save(

                AuditLog.builder()

                        .action("PAYMENT_SUCCESS")

                        .performedBy(event.getCustomerEmail())

                        .description(
                                "Payment Success : "
                                        + event.getPaymentReference())

                        .actionTime(LocalDateTime.now())

                        .build());

    }

}