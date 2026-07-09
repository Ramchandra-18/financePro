package com.financepro.financepro.kafka.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.financepro.financepro.kafka.constants.KafkaTopics;
import com.financepro.financepro.kafka.event.NotificationEvent;
import com.financepro.financepro.service.NotificationService;

@Service
public class NotificationConsumer {

    private final NotificationService notificationService;

    public NotificationConsumer(
            NotificationService notificationService) {

        this.notificationService = notificationService;
    }

    @KafkaListener(
            topics = KafkaTopics.NOTIFICATION,
            groupId = "notification-group")
    public void consume(NotificationEvent event) {

        notificationService.createNotification(

                event.getUserId(),

                event.getTitle(),

                event.getMessage());

    }

}