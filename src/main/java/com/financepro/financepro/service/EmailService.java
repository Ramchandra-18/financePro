package com.financepro.financepro.service;

public interface EmailService {

    void sendEmail(
            String to,
            String subject,
            String body);
}