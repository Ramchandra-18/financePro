package com.financepro.financepro.kafka.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.financepro.financepro.kafka.constants.KafkaTopics;
import com.financepro.financepro.kafka.event.LoanApprovedEvent;
import com.financepro.financepro.service.EmailService;

@Service
public class LoanEmailConsumer {

    private final EmailService emailService;

    public LoanEmailConsumer(EmailService emailService) {
        this.emailService = emailService;
    }

    @KafkaListener(
            topics = KafkaTopics.LOAN_APPROVED,
            groupId = "loan-email-group")
    public void consume(LoanApprovedEvent event) {

        emailService.sendEmail(
                event.getCustomerEmail(),
                "Loan Approved",
                "Dear " + event.getCustomerName()
                        + ",\n\n"
                        + "Congratulations! Your loan has been approved.\n\n"
                        + "Loan Number : " + event.getLoanNumber()
                        + "\nApproved Amount : ₹" + event.getApprovedAmount());
    }
}