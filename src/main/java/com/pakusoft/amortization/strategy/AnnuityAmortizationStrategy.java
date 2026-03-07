package com.pakusoft.amortization.strategy;

import com.pakusoft.amortization.model.AmortizationRow;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;



public class AnnuityAmortizationStrategy implements AmortizationStrategy {
    private static final MathContext MC = new MathContext(16, RoundingMode.HALF_UP);

    private static final int CURRENCY_SCALE = 4;

    @Override
    public List<AmortizationRow> generateAmortizationSchedule(BigDecimal loanPrincipal, BigDecimal annualInterestRate, int loanTermYears) {
        int totalPayments = loanTermYears * 12;
        BigDecimal monthlyInterestRate = annualInterestRate.divide(BigDecimal.valueOf(12), MC);
        BigDecimal monthlyPayment = computeAnnuityPayment(loanPrincipal, monthlyInterestRate, totalPayments);

        List<AmortizationRow> schedule = new ArrayList<>(totalPayments);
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

    private static BigDecimal round(BigDecimal value) {
        return value.setScale(CURRENCY_SCALE, RoundingMode.HALF_UP);
    }

}

