package com.pakusoft.amortization.domain.model;

import com.pakusoft.amortization.domain.model.AmortizationType;

import java.math.BigDecimal;


public record LoanDetails(
        BigDecimal loanPrincipal,
        BigDecimal annualInterestRate,
        int loanTermYears,
        AmortizationType amortizationType
) {}