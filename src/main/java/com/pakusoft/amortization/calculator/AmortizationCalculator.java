package com.pakusoft.amortization.calculator;

import com.pakusoft.amortization.strategy.AmortizationStrategy;
import com.pakusoft.amortization.model.AmortizationRow;
import com.pakusoft.amortization.model.LoanDetails;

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



