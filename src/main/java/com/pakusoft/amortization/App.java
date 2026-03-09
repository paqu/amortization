package com.pakusoft.amortization;

import com.pakusoft.amortization.application.port.in.GenerateAmortizationScheduleUseCase;
import com.pakusoft.amortization.application.usecase.GenerateAmortizationSchedule;
import com.pakusoft.amortization.domain.model.AmortizationRow;
import com.pakusoft.amortization.domain.model.AmortizationSchedule;
import com.pakusoft.amortization.domain.model.AmortizationType;
import com.pakusoft.amortization.domain.model.LoanDetails;

import java.math.BigDecimal;

/**
 * Demo
 *
 */
public class App 
{

    public static void main( String[] args ) {
        LoanDetails loan = new LoanDetails(
                BigDecimal.valueOf(100_000),
                BigDecimal.valueOf(0.05),
                20,
                AmortizationType.ANNUITY
        );
        GenerateAmortizationScheduleUseCase amortizationCalculator = new GenerateAmortizationSchedule();

        AmortizationSchedule annuitySchedule = amortizationCalculator.generateSchedule(loan);



        System.out.println("=== ANNUITY SCHEDULE ===");
        System.out.println();


        printSchedule(annuitySchedule);

        System.out.println();

    }
    private static void printSchedule(AmortizationSchedule schedule) {
        System.out.printf("%-4s | %-12s | %-12s | %-10s | %-12s | %-12s | %n",
                "#", "Bal.Start", "Installment", "Interest", "Principal", "Bal.End" );
        System.out.println("-".repeat(79));

        for (AmortizationRow row : schedule.rows()) {
            System.out.printf("%4d | %12.4f | %12.4f | %10.4f | %12.4f | %12.4f | %n",
                    row.period(),
                    row.beginningBalance(),
                    row.payment(),
                    row.interestPayment(),
                    row.principalPayment(),
                    row.endingBalance()
            );
        }
        // Totals
        var totalInterest = schedule.rows().stream()
                .map(AmortizationRow::interestPayment)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        var totalPrincipal = schedule.rows().stream()
                .map(AmortizationRow::principalPayment)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        var totalPaid = schedule.rows().stream()
                .map(AmortizationRow::payment)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        System.out.println("-".repeat(79));
        System.out.printf("%-4s   %-10s   %-12s   %12.2f   %10.2f   %12.2f%n",
                "TOT", "", "", totalPaid, totalInterest, totalPrincipal);
        System.out.printf("Final balance: %.2f (should be 0.00)%n",
                schedule.rows().getLast().endingBalance());

    }
}


