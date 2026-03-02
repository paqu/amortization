package com.pakusoft.amortization.model;

import java.math.BigDecimal;
import java.util.Objects;

public record MortgageDetails(
        BigDecimal principal,
        BigDecimal annualInterestRate,
        int termInYears,
        RepaymentType repaymentType
) {
}