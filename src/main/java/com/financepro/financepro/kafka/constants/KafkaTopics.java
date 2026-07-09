package com.financepro.financepro.kafka.constants;

public final class KafkaTopics {

    private KafkaTopics() {
    }

    public static final String LOAN_CREATED = "loan-created";

    public static final String LOAN_APPROVED = "loan-approved";

    public static final String PAYMENT_SUCCESS = "payment-success";

    public static final String NOTIFICATION = "notification-created";

    public static final String AUDIT = "audit-log";

}