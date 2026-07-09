package com.financepro.financepro.kafka.producer;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.financepro.financepro.kafka.constants.KafkaTopics;
import com.financepro.financepro.kafka.event.LoanCreatedEvent;

@Service
public class LoanProducer {

    private final KafkaTemplate<String, LoanCreatedEvent> kafkaTemplate;

    public LoanProducer(
            KafkaTemplate<String, LoanCreatedEvent> kafkaTemplate) {

        this.kafkaTemplate = kafkaTemplate;
    }

    public void publishLoanCreatedEvent(
            LoanCreatedEvent event) {

        kafkaTemplate.send(
                KafkaTopics.LOAN_CREATED,
                event);

        System.out.println(
                "Loan Created Event Published : "
                        + event.getLoanNumber());
    }

}