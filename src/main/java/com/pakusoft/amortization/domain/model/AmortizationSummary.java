package com.pakusoft.amortization.domain.model;

import java.math.BigDecimal;

public record AmortizationSummary(
        BigDecimal principal,
        BigDecimal interest,
        BigDecimal totalCost
) {}