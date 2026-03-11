package com.pakusoft.amortization.infrastructure.web.dto;

import java.math.BigDecimal;

public record AmortizationRowResponse(
        int period,
        BigDecimal openingBalance,
        BigDecimal payment,
        BigDecimal principalPayment,
        BigDecimal interestPayment,
        BigDecimal endingBalance
) {
}
