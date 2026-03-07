package com.pakusoft.amortization.strategy;


import com.pakusoft.amortization.model.AmortizationRow;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

public class LinearAmortizationStrategy implements AmortizationStrategy {
    private static final MathContext MC = new MathContext(16, RoundingMode.HALF_UP);

    private static final int CURRENCY_SCALE = 4;

    @Override
    public List<AmortizationRow> generateAmortizationSchedule(BigDecimal loanPrincipal, BigDecimal annualInterestRate, int loanTermYears) {
        int totalPayments = loanTermYears * 12;
        BigDecimal fixedPrincipal = round(loanPrincipal.divide(BigDecimal.valueOf(totalPayments), MC));
        BigDecimal monthlyInterestRate = annualInterestRate.divide(BigDecimal.valueOf(12), MC);

        List<AmortizationRow> schedule = new ArrayList<>(totalPayments);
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

            schedule.add(new AmortizationRow(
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
    private static BigDecimal round(BigDecimal value) {
        return value.setScale(CURRENCY_SCALE, RoundingMode.HALF_UP);
    }

}


