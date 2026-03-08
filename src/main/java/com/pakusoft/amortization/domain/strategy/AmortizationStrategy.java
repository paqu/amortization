package com.pakusoft.amortization.domain.strategy;

import com.pakusoft.amortization.domain.model.AmortizationRow;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.List;

public abstract class  AmortizationStrategy {

    protected static final MathContext MC = new MathContext(16, RoundingMode.HALF_UP);
    protected static final int CURRENCY_SCALE = 4;

    protected static BigDecimal round(BigDecimal value) {
        return value.setScale(CURRENCY_SCALE, RoundingMode.HALF_UP);
    }

    public abstract List<AmortizationRow> generateAmortizationSchedule(
            BigDecimal loanPrincipal,
            BigDecimal annualInterestRate,
            int loanTermYears
            );
}
