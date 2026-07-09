package com.financepro.financepro.exception;

public class LoanNotFoundException
        extends RuntimeException {

    public LoanNotFoundException(
            String message) {

        super(message);
        throw new LoanNotFoundException(
                "Loan Not Found");
    }
}