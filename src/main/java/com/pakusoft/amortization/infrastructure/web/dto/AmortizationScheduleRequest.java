package com.pakusoft.amortization.infrastructure.web.dto;

import com.pakusoft.amortization.domain.model.AmortizationType;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record AmortizationScheduleRequest(
        @NotNull(message = "Loan principal is required")
        @DecimalMin(value = "0.01", message = "Loan principal must be greater than 0")
        BigDecimal loanPrincipal,

        @NotNull(message = "Annual interest rate is required")
        @DecimalMin(value = "0.0", message = "Annual interest rate cannot be negative")
        BigDecimal annualInterestRate,

        @Min(value = 1, message = "Loan term must be at least 1 year")
        int loanTermYears,

        @NotNull(message = "Amortization type is required")
        AmortizationType amortizationType
) {}

