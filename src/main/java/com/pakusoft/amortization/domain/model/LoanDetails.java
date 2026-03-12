package com.pakusoft.amortization.domain.model;

import com.pakusoft.amortization.domain.exception.InvalidLoanDetailsException;

import java.math.BigDecimal;

public record LoanDetails(
        BigDecimal loanPrincipal,
        BigDecimal annualInterestRate,
        int loanTermYears,
        AmortizationType amortizationType
) {

    public LoanDetails {

        if (loanPrincipal == null || loanPrincipal.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidLoanDetailsException("Loan principal must be positive");
        }

        if (annualInterestRate == null || annualInterestRate.compareTo(BigDecimal.ZERO) < 0) {
            throw new InvalidLoanDetailsException("Annual interest rate cannot be negative");
        }

        if (loanTermYears <= 0) {
            throw new InvalidLoanDetailsException("Loan term must be at least 1 year");
        }

        if (amortizationType == null) {
            throw new InvalidLoanDetailsException("Amortization type is required");
        }
    }
}