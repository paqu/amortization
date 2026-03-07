package com.pakusoft.amortization.model;

import java.math.BigDecimal;


public record LoanDetails(
        BigDecimal loanPrincipal,
        BigDecimal annualInterestRate,
        int loanTermYears,
        AmortizationType amortizationType
) {}