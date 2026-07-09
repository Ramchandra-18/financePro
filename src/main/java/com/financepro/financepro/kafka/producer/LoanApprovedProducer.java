package com.financepro.financepro.kafka.producer;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.financepro.financepro.kafka.constants.KafkaTopics;
import com.financepro.financepro.kafka.event.LoanApprovedEvent;

@Service
public class LoanApprovedProducer {

    private final KafkaTemplate<String, LoanApprovedEvent> kafkaTemplate;

    public LoanApprovedProducer(
            KafkaTemplate<String, LoanApprovedEvent> kafkaTemplate) {

        this.kafkaTemplate = kafkaTemplate;
    }

    public void publish(LoanApprovedEvent event) {

        kafkaTemplate.send(
                KafkaTopics.LOAN_APPROVED,
                event);

        System.out.println(
                "Loan Approved Event Published : "
                        + event.getLoanNumber());
    }
    
}