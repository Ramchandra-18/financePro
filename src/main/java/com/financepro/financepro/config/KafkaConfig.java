package com.financepro.financepro.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.EnableKafka;

import com.financepro.financepro.kafka.constants.KafkaTopics;

@Configuration
@EnableKafka
public class KafkaConfig {

    @Bean
    NewTopic loanCreatedTopic() {
        return new NewTopic(KafkaTopics.LOAN_CREATED, 1, (short) 1);
    }

    @Bean
    NewTopic loanApprovedTopic() {
        return new NewTopic(KafkaTopics.LOAN_APPROVED, 1, (short) 1);
    }

    @Bean
    NewTopic paymentSuccessTopic() {
        return new NewTopic(KafkaTopics.PAYMENT_SUCCESS, 1, (short) 1);
    }

    @Bean
    NewTopic notificationTopic() {
        return new NewTopic(KafkaTopics.NOTIFICATION, 1, (short) 1);
    }

    @Bean
    NewTopic auditTopic() {
        return new NewTopic(KafkaTopics.AUDIT, 1, (short) 1);
    }
}