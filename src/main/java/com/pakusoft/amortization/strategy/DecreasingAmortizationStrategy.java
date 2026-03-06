package com.pakusoft.amortization.strategy;

import com.pakusoft.amortization.model.AmortizationRow;

import java.math.BigDecimal;
import java.util.List;

public class DecreasingAmortizationStrategy implements AmortizationStrategy {

    @Override
    public List<AmortizationRow> generateAmortizationSchedule(BigDecimal principal, BigDecimal annualRate, int termInYear) {
        return null;
    }
}


