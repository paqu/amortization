package com.pakusoft.amortization.domain.strategy;

import com.pakusoft.amortization.domain.model.AmortizationSchedule;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;

public abstract class  AmortizationStrategy {

    protected static final MathContext MC = new MathContext(16, RoundingMode.HALF_UP);
    protected static final int CURRENCY_SCALE = 4;

    protected static BigDecimal round(BigDecimal value) {
        return value.setScale(CURRENCY_SCALE, RoundingMode.HALF_UP);
    }

    public abstract AmortizationSchedule generateAmortizationSchedule(
            BigDecimal loanPrincipal,
            BigDecimal annualInterestRate,
            int loanTermYears
            );
}
