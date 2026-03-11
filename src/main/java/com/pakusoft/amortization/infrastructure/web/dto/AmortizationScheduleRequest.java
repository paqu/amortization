package com.pakusoft.amortization.infrastructure.web.dto;

import com.pakusoft.amortization.domain.model.AmortizationType;

import java.math.BigDecimal;

public record AmortizationScheduleRequest(
        BigDecimal loanPrincipal,
        BigDecimal annualInterestRate,
        int loanTermYears,
        AmortizationType amortizationType
) {
}
