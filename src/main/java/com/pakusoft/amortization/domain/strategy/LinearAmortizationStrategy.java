package com.pakusoft.amortization.domain.strategy;


import com.pakusoft.amortization.domain.model.AmortizationRow;
import com.pakusoft.amortization.domain.model.AmortizationSchedule;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class LinearAmortizationStrategy extends AmortizationStrategy {

    @Override
    public AmortizationSchedule generateAmortizationSchedule(BigDecimal loanPrincipal, BigDecimal annualInterestRate, int loanTermYears) {
        int totalPayments = loanTermYears * 12;
        BigDecimal fixedPrincipal = round(loanPrincipal.divide(BigDecimal.valueOf(totalPayments), MC));
        BigDecimal monthlyInterestRate = annualInterestRate.divide(BigDecimal.valueOf(12), MC);

        List<AmortizationRow> rows = new ArrayList<>(totalPayments);
        AmortizationSchedule schedule = new AmortizationSchedule(rows);
        BigDecimal remainingBalance = loanPrincipal;

        for (int period = 1; period <= totalPayments; period++) {


            BigDecimal openingBalance = remainingBalance;

            // 1. interest
            BigDecimal interestPayment = round(openingBalance.multiply(monthlyInterestRate, MC));

            BigDecimal principalPayment;
            if (period == totalPayments) {
                // Last installment: full remaining remainingBalance
                principalPayment = openingBalance;
            } else {
                principalPayment = fixedPrincipal;
            }

            BigDecimal payment = round(principalPayment.add(interestPayment, MC));
            BigDecimal endingBalance = round(openingBalance.subtract(principalPayment, MC));

            schedule.rows().add(new AmortizationRow(
                    period,
                    openingBalance,
                    payment,
                    principalPayment,
                    interestPayment,
                    endingBalance
            ));

            remainingBalance = endingBalance;
        }

        return schedule;

    }

}


