package com.pakusoft.amortization.application.usecase;

import com.pakusoft.amortization.application.port.in.GenerateAmortizationScheduleUseCase;
import com.pakusoft.amortization.domain.model.*;
import com.pakusoft.amortization.domain.strategy.AmortizationStrategy;

import java.util.List;

public class GenerateAmortizationSchedule implements GenerateAmortizationScheduleUseCase {

    @Override
    public List<AmortizationRow> generateSchedule(LoanDetails loan) {
        AmortizationStrategy strategy = loan.amortizationType().getStrategy();
        return strategy.generateAmortizationSchedule(
                loan.loanPrincipal(),
                loan.annualInterestRate(),
                loan.loanTermYears()
        );
    }
}