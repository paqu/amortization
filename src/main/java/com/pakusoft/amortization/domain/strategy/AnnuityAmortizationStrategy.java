package com.pakusoft.amortization.domain.strategy;

import com.pakusoft.amortization.domain.model.AmortizationRow;
import com.pakusoft.amortization.domain.model.AmortizationSchedule;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;



public class AnnuityAmortizationStrategy extends AmortizationStrategy {

    @Override
    public AmortizationSchedule generateAmortizationSchedule(BigDecimal loanPrincipal, BigDecimal annualInterestRate, int loanTermYears) {
        int totalPayments = loanTermYears * 12;
        BigDecimal monthlyInterestRate = annualInterestRate.divide(BigDecimal.valueOf(12), MC);
        BigDecimal monthlyPayment = computeAnnuityPayment(loanPrincipal, monthlyInterestRate, totalPayments);

        List<AmortizationRow> rows = new ArrayList<>(totalPayments);
        AmortizationSchedule schedule = new AmortizationSchedule(rows);
        BigDecimal remainingBalance = loanPrincipal;

        for (int period = 1; period <= totalPayments; period++) {

            BigDecimal openingBalance = remainingBalance;

            // 1. interest
            BigDecimal interestPayment = openingBalance.multiply(monthlyInterestRate, MC);
            interestPayment = round(interestPayment);

            BigDecimal payment;
            BigDecimal principalPayment;

            if (period == totalPayments) {
                // ── last installment: adjust for rounding drift
                principalPayment = openingBalance;
                payment = round(principalPayment.add(interestPayment, MC));
            } else {
                payment = monthlyPayment;
                principalPayment = round(payment.subtract(interestPayment, MC));
            }


            // 3. new balance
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
    /**
     * Annuity installment formula:
     * <pre>R = K * (i * (1+i)^n) / ((1+i)^n - 1)</pre>
     */
    private BigDecimal computeAnnuityPayment(BigDecimal loanPrincipal, BigDecimal monthlyInterestRate, int totalPeriods) {
        BigDecimal onePlusRate = BigDecimal.ONE.add(monthlyInterestRate, MC);

        BigDecimal compoundFactor = onePlusRate.pow(totalPeriods, MC);

        BigDecimal numerator = loanPrincipal.multiply(
                        monthlyInterestRate.multiply(compoundFactor, MC), MC);

        BigDecimal denominator = compoundFactor.subtract(BigDecimal.ONE, MC);

        BigDecimal payment = numerator.divide(denominator, MC);

        return round(payment);
    }


}

