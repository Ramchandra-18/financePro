package com.financepro.financepro.kafka.producer;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.financepro.financepro.kafka.constants.KafkaTopics;
import com.financepro.financepro.kafka.event.PaymentSuccessEvent;

@Service
public class PaymentProducer {

    private final KafkaTemplate<String, PaymentSuccessEvent> kafkaTemplate;

    public PaymentProducer(
            KafkaTemplate<String, PaymentSuccessEvent> kafkaTemplate) {

        this.kafkaTemplate = kafkaTemplate;
    }

    public void publish(PaymentSuccessEvent event) {

        kafkaTemplate.send(
                KafkaTopics.PAYMENT_SUCCESS,
                event);

    }

}