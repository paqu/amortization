package com.pakusoft.amortization.model;

import java.math.BigDecimal;

public record AmortizationRow(
        int period,
        BigDecimal beginningBalance,
        BigDecimal payment,
        BigDecimal principalPayment,
        BigDecimal interestPayment,
        BigDecimal endingBalance
) {}