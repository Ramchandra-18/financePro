package com.financepro.financepro.exception;

public class CustomerNotFoundException
        extends RuntimeException {

    public CustomerNotFoundException(
            String message) {

        super(message);
    }
}