package com.financepro.financepro.kafka.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.financepro.financepro.kafka.constants.KafkaTopics;
import com.financepro.financepro.kafka.event.LoanApprovedEvent;

@Service
public class LoanNotificationConsumer {

    @KafkaListener(
            topics = KafkaTopics.LOAN_APPROVED,
            groupId = "loan-notification-group")
    public void consume(LoanApprovedEvent event) {

        System.out.println(
                "Notification Created for Loan : "
                        + event.getLoanNumber());
    }
}