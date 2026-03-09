package com.pakusoft.amortization;

import com.pakusoft.amortization.application.port.in.GenerateAmortizationScheduleUseCase;
import com.pakusoft.amortization.application.usecase.GenerateAmortizationSchedule;
import com.pakusoft.amortization.domain.model.AmortizationRow;
import com.pakusoft.amortization.domain.model.AmortizationSchedule;
import com.pakusoft.amortization.domain.model.AmortizationType;
import com.pakusoft.amortization.domain.model.LoanDetails;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AmortizationCalculatorTest {

    private final GenerateAmortizationScheduleUseCase amortizationCalculator = new GenerateAmortizationSchedule();
    @Test
    void testAnnuityScheduleTotalPrincipal() {
        LoanDetails loan = new LoanDetails(
                BigDecimal.valueOf(100_000),
                BigDecimal.valueOf(0.06),
                1,
                AmortizationType.ANNUITY
        );

        AmortizationSchedule schedule = amortizationCalculator.generateSchedule(loan);

        BigDecimal totalPrincipal = schedule.rows().stream()
                .map(AmortizationRow::principalPayment)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        assertEquals(loan.loanPrincipal().setScale(2, RoundingMode.HALF_UP), totalPrincipal.setScale(2, RoundingMode.HALF_UP),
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

        AmortizationSchedule schedule = amortizationCalculator.generateSchedule(loan);

        BigDecimal previousPayment = schedule.rows().get(0).payment();
        for (AmortizationRow row : schedule.rows()) {
            assertTrue(row.payment().compareTo(previousPayment) <= 0,
                    "The payment in a linear schedule must be less than or equal to the previous payment");
            previousPayment = row.payment();
        }

        BigDecimal totalPrincipal = schedule.rows().stream()
                .map(AmortizationRow::principalPayment)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        assertEquals(loan.loanPrincipal().setScale(2, RoundingMode.HALF_UP), totalPrincipal.setScale(2, RoundingMode.HALF_UP));
    }

    @Test
    void testClosingBalanceEndsAtZero() {
        LoanDetails loan = new LoanDetails(
                BigDecimal.valueOf(50_000),
                BigDecimal.valueOf(0.05),
                2,
                AmortizationType.ANNUITY
        );

        AmortizationSchedule schedule = amortizationCalculator.generateSchedule(loan);
        BigDecimal closingBalance = schedule.rows().get(schedule.rows().size() - 1).endingBalance();


        assertEquals(BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP), closingBalance.setScale(2, RoundingMode.HALF_UP),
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

        AmortizationSchedule schedule = amortizationCalculator.generateSchedule(loan);

        for (AmortizationRow row : schedule.rows()) {
            BigDecimal sum = row.principalPayment().add(row.interestPayment());
            assertEquals(row.payment().setScale(2, RoundingMode.HALF_UP), sum.setScale(2, RoundingMode.HALF_UP),
                    "The payment should equal the sum of principalPayment and interestPayment"
                    );
        }
    }
    @Test
    void testAnnuityScheduleMatchesExpectedValues() {

        LoanDetails loan = new LoanDetails(
                BigDecimal.valueOf(100_000),
                BigDecimal.valueOf(0.05),
                1,
                AmortizationType.ANNUITY
        );

        AmortizationSchedule schedule = amortizationCalculator.generateSchedule(loan);

        AmortizationSchedule expected = new AmortizationSchedule(List.of(
                new AmortizationRow(1,  bd("100000.0000"), bd("8560.75"), bd("8144.08"), bd("416.67"), bd("91855.92")),
                new AmortizationRow(2,  bd("91855.9185"), bd("8560.75"), bd("8178.02"), bd("382.73"), bd("83677.90")),
                new AmortizationRow(3,  bd("83677.9033"), bd("8560.75"), bd("8212.09"), bd("348.66"), bd("75465.81")),
                new AmortizationRow(4,  bd("75465.8131"), bd("8560.75"), bd("8246.31"), bd("314.44"), bd("67219.51")),
                new AmortizationRow(5,  bd("67219.5058"), bd("8560.75"), bd("8280.67"), bd("280.08"), bd("58938.84")),
                new AmortizationRow(6,  bd("58938.8389"), bd("8560.75"), bd("8315.17"), bd("245.58"), bd("50623.67")),
                new AmortizationRow(7,  bd("50623.6692"), bd("8560.75"), bd("8349.82"), bd("210.93"), bd("42273.85")),
                new AmortizationRow(8,  bd("42273.8530"), bd("8560.75"), bd("8384.61"), bd("176.14"), bd("33889.25")),
                new AmortizationRow(9,  bd("33889.2458"), bd("8560.75"), bd("8419.54"), bd("141.21"), bd("25469.70")),
                new AmortizationRow(10, bd("25469.7028"), bd("8560.75"), bd("8454.62"), bd("106.12"), bd("17015.08")),
                new AmortizationRow(11, bd("17015.0784"), bd("8560.75"), bd("8489.85"), bd("70.90"),  bd("8525.23")),
                new AmortizationRow(12, bd("8525.2264"),  bd("8560.75"), bd("8525.23"), bd("35.52"),  bd("0.00"))
        ));

        assertEquals(expected.rows().size(), schedule.rows().size(), "Schedule size mismatch");

        for (int i = 0; i < expected.rows().size(); i++) {

            AmortizationRow actual = schedule.rows().get(i);
            AmortizationRow exp = expected.rows().get(i);

            assertEquals(exp.period(), actual.period(), "Period mismatch at row " + (i + 1));

            assertEquals(
                    exp.beginningBalance().setScale(2, RoundingMode.HALF_UP),
                    actual.beginningBalance().setScale(2, RoundingMode.HALF_UP),
                    "Beginning balance mismatch at row " + (i + 1)
            );

            assertEquals(
                    exp.payment().setScale(2, RoundingMode.HALF_UP),
                    actual.payment().setScale(2, RoundingMode.HALF_UP),
                    "Payment mismatch at row " + (i + 1)
            );

            assertEquals(
                    exp.principalPayment().setScale(2, RoundingMode.HALF_UP),
                    actual.principalPayment().setScale(2, RoundingMode.HALF_UP),
                    "Principal mismatch at row " + (i + 1)
            );

            assertEquals(
                    exp.interestPayment().setScale(2, RoundingMode.HALF_UP),
                    actual.interestPayment().setScale(2, RoundingMode.HALF_UP),
                    "Interest mismatch at row " + (i + 1)
            );

        }
    }

    private static BigDecimal bd(String value) {
        return new BigDecimal(value);
    }
}

