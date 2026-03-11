package com.pakusoft.amortization.infrastructure.web;

import com.pakusoft.amortization.application.port.in.GenerateAmortizationScheduleUseCase;
import com.pakusoft.amortization.domain.model.AmortizationSchedule;
import com.pakusoft.amortization.domain.model.AmortizationType;
import com.pakusoft.amortization.domain.model.LoanDetails;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/v1/amortization-schedules")
public class AmortizationScheduleController {
    private final GenerateAmortizationScheduleUseCase useCase;

    public AmortizationScheduleController(GenerateAmortizationScheduleUseCase useCase) {
        this.useCase = useCase;
    }

    @PostMapping
    public AmortizationScheduleResponse generateSchedule(
            @RequestBody AmortizationScheduleRequest request
    ) {

        LoanDetails loan = new LoanDetails(
                request.loanPrincipal(),
                request.annualInterestRate(),
                request.loanTermYears(),
                request.amortizationType()

        );
        var schedule = useCase.generateSchedule(loan);

        return AmortizationScheduleResponse.from(schedule);
    }
}
record AmortizationScheduleRequest(
        BigDecimal loanPrincipal,
        BigDecimal annualInterestRate,
        int loanTermYears,
        AmortizationType amortizationType
) {}
record AmortizationRowResponse(
        int period,
        BigDecimal openingBalance,
        BigDecimal payment,
        BigDecimal principalPayment,
        BigDecimal interestPayment,
        BigDecimal endingBalance
) {}
record AmortizationScheduleResponse(
        List<AmortizationRowResponse> rows
) {
    public static AmortizationScheduleResponse from(AmortizationSchedule schedule) {
        List<AmortizationRowResponse> rows = schedule.rows().stream()
                .map(r -> new AmortizationRowResponse(
                        r.period(),
                        r.beginningBalance(),
                        r.payment(),
                        r.principalPayment(),
                        r.interestPayment(),
                        r.endingBalance()
                ))
                .toList();
        return new AmortizationScheduleResponse(rows);
    }
}