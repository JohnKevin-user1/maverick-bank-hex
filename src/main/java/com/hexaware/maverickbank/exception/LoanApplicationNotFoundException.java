package com.hexaware.maverickbank.exception;

public class LoanApplicationNotFoundException
        extends RuntimeException {

    public LoanApplicationNotFoundException(String message) {
        super(message);
    }

}