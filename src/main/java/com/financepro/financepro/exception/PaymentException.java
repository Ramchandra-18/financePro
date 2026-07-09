package com.financepro.financepro.exception;

public class PaymentException
        extends RuntimeException {

    public PaymentException(
            String message) {

        super(message);
    }
}