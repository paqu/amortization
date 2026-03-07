package com.pakusoft.amortization.strategy;

import com.pakusoft.amortization.model.AmortizationRow;

import java.math.BigDecimal;
import java.util.List;

public interface AmortizationStrategy {

    public List<AmortizationRow> generateAmortizationSchedule(
            BigDecimal loanPrincipal,
            BigDecimal annualInterestRate,
            int loanTermYears
            );
}
