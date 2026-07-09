package com.financepro.financepro.kafka.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.financepro.financepro.kafka.constants.KafkaTopics;
import com.financepro.financepro.kafka.event.LoanCreatedEvent;

@Service
public class LoanConsumer {

    @KafkaListener(
            topics = KafkaTopics.LOAN_CREATED,
            groupId = "financepro-group")
    public void consume(
            LoanCreatedEvent event) {

        System.out.println(
                "Loan Event Received : "
                        + event);
    }

}