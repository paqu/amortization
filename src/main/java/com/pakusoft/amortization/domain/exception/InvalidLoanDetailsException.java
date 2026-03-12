package com.pakusoft.amortization.domain.exception;

public class InvalidLoanDetailsException extends RuntimeException {

    public InvalidLoanDetailsException(String message) {
        super(message);
    }
}