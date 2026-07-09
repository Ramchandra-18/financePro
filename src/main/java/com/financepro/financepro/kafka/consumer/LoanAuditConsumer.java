package com.financepro.financepro.kafka.consumer;

import java.time.LocalDateTime;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.financepro.financepro.entity.AuditLog;
import com.financepro.financepro.kafka.constants.KafkaTopics;
import com.financepro.financepro.kafka.event.LoanApprovedEvent;
import com.financepro.financepro.repository.AuditLogRepository;

@Service
public class LoanAuditConsumer {

    private final AuditLogRepository auditLogRepository;

    public LoanAuditConsumer(
            AuditLogRepository auditLogRepository) {

        this.auditLogRepository = auditLogRepository;
    }

    @KafkaListener(
            topics = KafkaTopics.LOAN_APPROVED,
            groupId = "loan-audit-group")
    public void consume(LoanApprovedEvent event) {

        AuditLog log = AuditLog.builder()
                .action("LOAN_APPROVED")
                .performedBy(event.getApprovedBy())
                .description(
                        "Loan Approved : "
                                + event.getLoanNumber())
                .actionTime(LocalDateTime.now())
                .build();

        auditLogRepository.save(log);
    }
}