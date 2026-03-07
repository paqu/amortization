package com.pakusoft.amortization;

import com.pakusoft.amortization.calculator.AmortizationCalculator;
import com.pakusoft.amortization.model.*;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AmortizationCalculatorTest {

    private final AmortizationCalculator amortizationCalculator = new AmortizationCalculator();

    @Test
    void testAnnuityScheduleTotalPrincipal() {
        LoanDetails loan = new LoanDetails(
                BigDecimal.valueOf(100_000),
                BigDecimal.valueOf(0.06),
                1,
                AmortizationType.ANNUITY
        );

        List<AmortizationRow> schedule = amortizationCalculator.generateSchedule(loan);

        BigDecimal totalPrincipal = schedule.stream()
                .map(AmortizationRow::principalPayment)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        assertEquals(loan.loanPrincipal().setScale(4), totalPrincipal.setScale(4),
                "The sum of principal payments should equal the original loan principal");
    }

    @Test
    void testLinearScheduleDecreasingPayments() {
        LoanDetails loan = new LoanDetails(
                BigDecimal.valueOf(120_000),
                BigDecimal.valueOf(0.06),
                1,
                AmortizationType.LINEAR
        );

        List<AmortizationRow> schedule = amortizationCalculator.generateSchedule(loan);

        // rata malejąca
        BigDecimal previousPayment = schedule.get(0).payment();
        for (AmortizationRow row : schedule) {
            assertTrue(row.payment().compareTo(previousPayment) <= 0,
                    "The payment in a linear schedule must be less than or equal to the previous payment");
            previousPayment = row.payment();
        }

        // suma kapitału
        BigDecimal totalPrincipal = schedule.stream()
                .map(AmortizationRow::principalPayment)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        assertEquals(loan.loanPrincipal().setScale(4), totalPrincipal.setScale(4));
    }

    @Test
    void testClosingBalanceEndsAtZero() {
        LoanDetails loan = new LoanDetails(
                BigDecimal.valueOf(50_000),
                BigDecimal.valueOf(0.05),
                2,
                AmortizationType.ANNUITY
        );

        List<AmortizationRow> schedule = amortizationCalculator.generateSchedule(loan);
        BigDecimal closingBalance = schedule.get(schedule.size() - 1).endingBalance();

        assertEquals(BigDecimal.ZERO.setScale(4), closingBalance.setScale(4),
                "The remaining principal after the last payment should be 0");
    }

    @Test
    void testInterestAndPrincipalSumEqualsPayment() {
        LoanDetails loan = new LoanDetails(
                BigDecimal.valueOf(80_000),
                BigDecimal.valueOf(0.04),
                3,
                AmortizationType.ANNUITY
        );

        List<AmortizationRow> schedule = amortizationCalculator.generateSchedule(loan);

        for (AmortizationRow row : schedule) {
            BigDecimal sum = row.principalPayment().add(row.interestPayment());
            assertEquals(row.payment().setScale(4), sum.setScale(4),
                    "The payment should equal the sum of principalPayment and interestPayment"
                    );
        }
    }
}

