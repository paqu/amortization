package com.pakusoft.amortization.infrastructure.web;

import com.pakusoft.amortization.application.port.in.GenerateAmortizationScheduleUseCase;
import com.pakusoft.amortization.domain.model.LoanDetails;
import com.pakusoft.amortization.infrastructure.web.dto.AmortizationScheduleRequest;
import com.pakusoft.amortization.infrastructure.web.dto.AmortizationScheduleResponse;
import com.pakusoft.amortization.infrastructure.web.mapper.AmortizationScheduleMapper;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/amortization-schedules")
public class AmortizationScheduleController {
    private final GenerateAmortizationScheduleUseCase useCase;

    public AmortizationScheduleController(GenerateAmortizationScheduleUseCase useCase) {
        this.useCase = useCase;
    }

    @PostMapping
    public ResponseEntity<AmortizationScheduleResponse> generateSchedule(
         @Valid @RequestBody AmortizationScheduleRequest request
    ) {

        LoanDetails loan = new LoanDetails(
                request.loanPrincipal(),
                request.annualInterestRate(),
                request.loanTermYears(),
                request.amortizationType()

        );
        var schedule = useCase.generateSchedule(loan);

        return ResponseEntity.ok(AmortizationScheduleMapper.toResponse(schedule));
    }
}

