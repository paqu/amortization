package com.pakusoft.amortization.calculator;

import com.pakusoft.amortization.domain.strategy.AmortizationStrategy;
import com.pakusoft.amortization.domain.model.AmortizationRow;
import com.pakusoft.amortization.domain.model.LoanDetails;

import java.util.List;

public class AmortizationCalculator {
    public List<AmortizationRow> generateSchedule(LoanDetails loan) {
        AmortizationStrategy strategy = loan.amortizationType().getStrategy();
        return strategy.generateAmortizationSchedule(
                loan.loanPrincipal(),
                loan.annualInterestRate(),
                loan.loanTermYears()
        );
    }
}



