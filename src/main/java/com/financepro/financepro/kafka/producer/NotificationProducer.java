package com.financepro.financepro.kafka.producer;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.financepro.financepro.kafka.constants.KafkaTopics;
import com.financepro.financepro.kafka.event.NotificationEvent;

@Service
public class NotificationProducer {

    private final KafkaTemplate<String, NotificationEvent> kafkaTemplate;

    public NotificationProducer(
            KafkaTemplate<String, NotificationEvent> kafkaTemplate) {

        this.kafkaTemplate = kafkaTemplate;
    }

    public void publish(NotificationEvent event) {

        kafkaTemplate.send(
                KafkaTopics.NOTIFICATION,
                event);

    }

}